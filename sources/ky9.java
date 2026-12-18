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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ky9 extends qsc {
    public static final ArrayList E4 = new ArrayList();
    public final v4c A3;
    public final d99 A4;
    public int B3;
    public final ArrayList B4;
    public int C3;
    public ar9 C4;
    public int D3;
    public int D4;
    public boolean E3;
    public float F3;
    public float G3;
    public float H3;
    public float I3;
    public View J3;
    public la2 K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public boolean O3;
    public TL_iv.pageTableCell P3;
    public TL_iv.pageTableCell Q3;
    public long R3;
    public float S3;
    public float T3;
    public boolean U3;
    public xw9 V3;
    public int W3;
    public yv9 X3;
    public final na2 Y3;
    public ArrayList Z3;
    public int a4;
    public int b4;
    public int c4;
    public boolean d4;
    public mm0 e4;
    public boolean f4;
    public final cy9 g4;
    public final ix9 h4;
    public final dy9 i4;
    public final ey9 j4;
    public final fy9 k4;
    public final IdentityHashMap l4;
    public final IdentityHashMap m4;
    public mm0 n4;
    public mm0 o4;
    public final gy9 p4;
    public final px9 q4;
    public final int r3;
    public final qx9 r4;
    public final f6c s3;
    public final rx9 s4;
    public final iy9 t3;
    public final sx9 t4;
    public ug7 u3;
    public t1a u4;
    public boolean v3;
    public y56 v4;
    public TL_iv.RichMessage w3;
    public int w4;
    public final ArrayList x3;
    public int x4;
    public final HashMap y3;
    public final jx9 y4;
    public final xx9 z3;
    public final tx9 z4;

    public ky9(Context context, int i, f6c f6cVar, iy9 iy9Var) {
        super(context, i, 0, false, new zx8(r1, (byte) 14), new dp9((Object) r1, (byte) 5), null, f6cVar);
        this.v3 = true;
        this.x3 = new ArrayList();
        this.y3 = new HashMap();
        this.B3 = -1;
        this.C3 = -1;
        this.D3 = 0;
        this.Y3 = new na2(this, (byte) 3);
        this.d4 = true;
        this.g4 = new cy9(this);
        this.h4 = new ix9(this);
        this.i4 = new dy9(this);
        this.j4 = new ey9(this);
        this.k4 = new fy9(this);
        this.l4 = new IdentityHashMap();
        this.m4 = new IdentityHashMap();
        this.p4 = new gy9(this);
        this.q4 = new px9(this);
        this.r4 = new qx9(this);
        this.s4 = new rx9(this);
        this.t4 = new sx9(this);
        this.w4 = -1;
        this.x4 = -1;
        this.y4 = new jx9(this);
        this.z4 = new tx9(this);
        d99 d99Var = new d99((Object) this, (byte) 6);
        this.A4 = d99Var;
        this.B4 = new ArrayList();
        this.D4 = -1;
        ky9[] ky9VarArr = {this};
        this.r3 = i;
        this.s3 = f6cVar;
        this.t3 = iy9Var;
        this.k3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        L1(new zx8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        G1(true);
        xx9 xx9Var = new xx9(this, iy9Var);
        this.z3 = xx9Var;
        xx9Var.Q(this);
        xx9Var.z0 = this.j3;
        v4c m = xx9Var.m(context);
        this.A3 = m;
        cm.E2(m);
        xx9Var.D = new zx9(this, iy9Var);
        l(new kl1(this, iy9Var, (byte) 11));
        this.V3 = new xw9(d99Var);
    }

    public static boolean A3(mm0 mm0Var) {
        return mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || H3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !g2a.y(pageBlock).isEmpty()) ? false : true;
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

    public static boolean I3(mm0 mm0Var) {
        return mm0Var != null && !mm0Var.i && !A3(mm0Var) && (mm0Var.b instanceof TL_iv.pageBlockParagraph) && mm0Var.c == 0 && mm0Var.d == 0 && !mm0Var.e && mm0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void M2(mm0 mm0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            nc7 nc7Var = mm0Var.g;
            if (nc7Var == null || !nc7Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = mm0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    mm0Var.b.caption.text = new TL_iv.textEmpty();
                    mm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            nc7 nc7Var2 = mm0Var.g;
            if (nc7Var2 == null || !nc7Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = mm0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    mm0Var.b.caption.text = new TL_iv.textEmpty();
                    mm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mm0Var.b);
                return;
            }
            return;
        }
        boolean E3 = E3(pageBlock);
        TL_iv.PageBlock pageBlock4 = mm0Var.b;
        if (E3) {
            ArrayList j3 = j3(pageBlock4);
            List U3 = U3(mm0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; j3 != null && i < j3.size() && i < U3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) j3.get(i);
                if (((nc7) U3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        dv9.d(pageBlock5);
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
            if (mm0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = mm0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = mm0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            dv9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            nc7 nc7Var3 = mm0Var.g;
            if (nc7Var3 == null || !nc7Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = mm0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    mm0Var.b.caption.text = new TL_iv.textEmpty();
                    mm0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            nc7 nc7Var4 = mm0Var.g;
            if (nc7Var4 != null && (document = nc7Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (nc7Var4 == null || !nc7Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = mm0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                dv9.d(pageBlock7);
                arrayList.add(mm0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = bz9.Q;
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
            arrayList.add(mm0Var.b);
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
                            k1c.c(pagetablecell, "");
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
                    arrayList.add(new mm0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        V1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        mm0 mm0Var = new mm0(pageBlock, i, i2);
                        mm0Var.e = z2;
                        mm0Var.f = z3;
                        arrayList.add(mm0Var);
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

    public static TL_iv.PageBlock Q3(mm0 mm0Var, nc7 nc7Var) {
        boolean E3 = E3(mm0Var.b);
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (!E3) {
            return pageBlock;
        }
        ArrayList j3 = j3(pageBlock);
        ArrayList arrayList = mm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(nc7Var) : -1;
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
    public static void R3(ky9[] ky9VarArr, ArrayList arrayList, ksc kscVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        ky9 ky9Var = ky9VarArr[0];
        if (ky9Var != null) {
            ArrayList arrayList3 = ky9Var.x3;
            ky9Var.c2();
            ArrayList arrayList4 = ky9Var.B4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                mm0 mm0Var = (mm0) arrayList3.get(i4);
                boolean z3 = mm0Var.i;
                ArrayList arrayList5 = mm0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new x11((byte) 1));
                    }
                    if (mm0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            mm0 mm0Var2 = null;
            while (i8 < arrayList3.size()) {
                mm0 mm0Var3 = (mm0) arrayList3.get(i8);
                boolean z5 = mm0Var3.i;
                ArrayList arrayList7 = mm0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        nk4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                kscVar.L();
                                i9 = 0;
                            }
                            int i12 = mv9.b;
                            zqc M = zqc.M(mv9.class);
                            M.H = mm0Var3;
                            arrayList.add(M);
                            arrayList4.add(mm0Var3);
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
                    if (A3(mm0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) mm0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    kscVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                kscVar.M();
                                i9 = i;
                            }
                            sx9 sx9Var = ky9Var.t4;
                            int i14 = kv9.b;
                            zqc M2 = zqc.M(kv9.class);
                            M2.H = mm0Var3;
                            M2.I = sx9Var;
                            arrayList.add(M2);
                            arrayList4.add(mm0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(mm0Var3);
                    } else if (i13 == 0) {
                        if (mm0Var2 != null) {
                            ArrayList arrayList8 = mm0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || ky9Var.y3.containsKey(l)) {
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
                        if (mm0Var2 != null) {
                            ky9Var.v3(mm0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                kscVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            kscVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = mm0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            ix9 ix9Var = ky9Var.h4;
                            int i17 = ov9.b;
                            zqc M3 = zqc.M(ov9.class);
                            M3.H = mm0Var3;
                            M3.I = ix9Var;
                            arrayList.add(M3);
                        } else if (G3(pageBlock)) {
                            dy9 dy9Var = ky9Var.i4;
                            int i18 = gz9.b;
                            zqc M4 = zqc.M(gz9.class);
                            M4.d = (int) mm0Var3.a;
                            M4.H = mm0Var3;
                            M4.I = dy9Var;
                            arrayList.add(M4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = mm0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                ey9 ey9Var = ky9Var.j4;
                                int i19 = su9.b;
                                zqc M5 = zqc.M(su9.class);
                                M5.H = mm0Var3;
                                M5.I = ey9Var;
                                arrayList.add(M5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                fy9 fy9Var = ky9Var.k4;
                                int i20 = qv9.b;
                                zqc M6 = zqc.M(qv9.class);
                                M6.H = mm0Var3;
                                M6.I = fy9Var;
                                arrayList.add(M6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                gy9 gy9Var = ky9Var.p4;
                                int i21 = az9.b;
                                zqc M7 = zqc.M(az9.class);
                                M7.H = mm0Var3;
                                M7.I = gy9Var;
                                arrayList.add(M7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                px9 px9Var = ky9Var.q4;
                                int i22 = cz9.b;
                                zqc M8 = zqc.M(cz9.class);
                                M8.H = mm0Var3;
                                M8.I = px9Var;
                                arrayList.add(M8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                rx9 rx9Var = ky9Var.s4;
                                int i23 = r1a.b;
                                zqc M9 = zqc.M(r1a.class);
                                M9.H = mm0Var3;
                                M9.I = rx9Var;
                                arrayList.add(M9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                cy9 cy9Var = ky9Var.g4;
                                int i24 = zu9.b;
                                zqc M10 = zqc.M(zu9.class);
                                M10.H = mm0Var3;
                                M10.I = cy9Var;
                                arrayList.add(M10);
                            } else {
                                mm0Var3.p = i8 == 0;
                                mm0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (mm0Var3.b instanceof TL_iv.pageBlockParagraph) && (((mm0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        tx9 tx9Var = ky9Var.z4;
                                        int i25 = e2a.b;
                                        zqc M11 = zqc.M(e2a.class);
                                        M11.H = mm0Var3;
                                        M11.I = tx9Var;
                                        M11.s = z2;
                                        arrayList.add(M11);
                                        arrayList4.add(mm0Var3);
                                        mm0Var2 = mm0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                tx9 tx9Var2 = ky9Var.z4;
                                int i252 = e2a.b;
                                zqc M112 = zqc.M(e2a.class);
                                M112.H = mm0Var3;
                                M112.I = tx9Var2;
                                M112.s = z2;
                                arrayList.add(M112);
                                arrayList4.add(mm0Var3);
                                mm0Var2 = mm0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(mm0Var3);
                        mm0Var2 = mm0Var3;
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
                kscVar.L();
            }
            if (mm0Var2 != null) {
                ky9Var.v3(mm0Var2, E4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                mm0 mm0Var4 = (mm0) arrayList4.get(i27);
                mm0Var4.n = false;
                mm0Var4.o = false;
                mm0Var4.l = 0;
                mm0Var4.m = 0;
                int size2 = mm0Var4.k.size();
                if (size2 != 0) {
                    mm0 mm0Var5 = i27 > 0 ? (mm0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    mm0 mm0Var6 = i28 < arrayList4.size() ? (mm0) arrayList4.get(i28) : null;
                    mm0Var4.l = size2 - t4(mm0Var4, mm0Var5);
                    int t4 = size2 - t4(mm0Var4, mm0Var6);
                    mm0Var4.m = t4;
                    mm0Var4.n = mm0Var4.l > 0 ? i26 : 0;
                    mm0Var4.o = t4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List U3(mm0 mm0Var) {
        if (mm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (E3(mm0Var.b)) {
            ArrayList arrayList = mm0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        nc7 nc7Var = mm0Var.g;
        return nc7Var != null ? Collections.singletonList(nc7Var) : Collections.EMPTY_LIST;
    }

    public static void V1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mm0 mm0Var = new mm0(pageblockparagraph, i, i2);
        mm0Var.e = z;
        mm0Var.f = z2;
        arrayList.add(mm0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yv9 V3(View view) {
        if (view instanceof g2a) {
            return ((g2a) view).getEditText();
        }
        if (view instanceof ev9) {
            return ((ev9) view).getCaptionEditText();
        }
        if (view instanceof lv9) {
            return ((lv9) view).getEditText();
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

    public static t1a X2(yv9 yv9Var) {
        for (ViewParent parent = yv9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof t1a) {
                return (t1a) parent;
            }
        }
        return null;
    }

    public static nc7 X3(p07 p07Var, String str) {
        nc7 nc7Var = new nc7();
        nc7Var.b = p07Var.b;
        nc7Var.e = str;
        nc7Var.j = p07Var.F;
        nc7Var.k = p07Var.G;
        String str2 = p07Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        nc7Var.l = z ? 0 : p07Var.J;
        nc7Var.m = z ? 0 : p07Var.K;
        nc7Var.a = (byte) 1;
        nc7Var.f = 0.0f;
        return nc7Var;
    }

    public static boolean Y4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(i2a.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!k1c.g(pagetablerow.cells.get(i2)).isEmpty()) {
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
                    arrayList.add(new mm0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    Z2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    mm0 mm0Var = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    mm0Var.i = true;
                    arrayList.add(mm0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = hv9.a();
                    Z2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((mm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new mm0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout Z4(t1a t1aVar, boolean z) {
        w1a m;
        k1c model = t1aVar.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : t1aVar.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (k1c.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = t1aVar.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return t1aVar;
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

    public static int[] l5(t1a t1aVar) {
        k1c k1cVar = t1aVar.J;
        for (int size = k1cVar != null ? k1cVar.g.size() : 0; size >= 0; size--) {
            yv9 m = t1aVar.m(size);
            int length = m != null ? m.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean o3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || G3(pageBlock);
    }

    public static boolean o4(yv9 yv9Var, float f, float f2) {
        if (yv9Var != null && yv9Var.getVisibility() == 0) {
            yv9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= yv9Var.getWidth() && f4 <= yv9Var.getHeight()) {
                int offsetForPosition = yv9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                yv9Var.Q();
                yv9Var.setSelection(Math.max(0, Math.min(offsetForPosition, yv9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int s4(int i, mm0 mm0Var, boolean z) {
        if (mm0Var == null) {
            return cm.M(2.0f);
        }
        return le9.y(16.0f, Math.max(0, i - (mm0Var.k.size() - (z ? mm0Var.l : mm0Var.m))), cm.M(2.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                ((g2a) childAt).setLocked(z);
            } else if (childAt instanceof t1a) {
                ((t1a) childAt).setLocked(z);
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).setLocked(z);
            } else if (childAt instanceof pv9) {
                childAt.invalidate();
            }
        }
    }

    public static int t4(mm0 mm0Var, mm0 mm0Var2) {
        ArrayList arrayList = mm0Var.k;
        int i = 0;
        if (mm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mm0Var2.k;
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
            arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            boolean z = mm0Var.i;
            ArrayList arrayList2 = mm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new x11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mm0 mm0Var2 = (mm0) arrayList.get(i3);
            ArrayList arrayList3 = mm0Var2.k;
            if (arrayList3.size() == 1 && (mm0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mm0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.y3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mm0Var2.b = pageblockblockquote;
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
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                return;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (mm0Var.c > 0 && mm0Var.d > 0 && !H3(mm0Var.b)) {
                int i2 = mm0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    mm0 mm0Var2 = (mm0) arrayList.get(i4);
                    int i5 = mm0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !H3(mm0Var2.b)) {
                        if (mm0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                mm0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList B2() {
        TLRPC.Document document;
        nc7 nc7Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            mm0 mm0Var = (mm0) arrayList2.get(i);
            if ((mm0Var.b instanceof TL_iv.pageBlockDocument) && (nc7Var = mm0Var.g) != null && nc7Var.b() && (document2 = mm0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) mm0Var.b).document_id = document2.id;
            }
            for (nc7 nc7Var2 : U3(mm0Var)) {
                if (nc7Var2.b() && (document = nc7Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(nc7Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean B3() {
        int i;
        xx9 xx9Var = this.z3;
        return xx9Var != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0 && A3(H4(i));
    }

    public final void B4(String str) {
        xx9 xx9Var = this.z3;
        Z1(xx9Var.p0, xx9Var.r0, xx9Var.s0, xx9Var.u0, str.split("\n", -1));
    }

    public final ArrayList C2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                if (nc7Var.b() && (document = nc7Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(nc7Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final nc7 C4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document V2 = V2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (V2 != null) {
                nc7 nc7Var = new nc7();
                nc7Var.c = true;
                nc7Var.a = (byte) 2;
                nc7Var.h = V2;
                nc7Var.i = V2;
                return nc7Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document V22 = V2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (V22 != null) {
                nc7 nc7Var2 = new nc7();
                nc7Var2.d = true;
                nc7Var2.a = (byte) 2;
                nc7Var2.h = V22;
                return nc7Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document V23 = V2(pageblockvideo.video_id);
                if (V23 != null) {
                    nc7 nc7Var3 = new nc7();
                    nc7Var3.b = true;
                    nc7Var3.a = (byte) 2;
                    nc7Var3.h = V23;
                    nc7Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < V23.attributes.size(); i++) {
                        if (V23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) V23.attributes.get(i);
                            nc7Var3.j = tL_documentAttributeVideo.w;
                            nc7Var3.k = tL_documentAttributeVideo.h;
                            return nc7Var3;
                        }
                    }
                    return nc7Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.x3.size()) {
                            for (nc7 nc7Var4 : U3((mm0) this.x3.get(i2))) {
                                if (nc7Var4 != null && (photo = nc7Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            TL_iv.RichMessage richMessage = this.w3;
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
                            HashMap hashMap = iz9.a;
                            synchronized (iz9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) iz9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    nc7 nc7Var5 = new nc7();
                    nc7Var5.a = (byte) 2;
                    nc7Var5.g = photo;
                    nc7Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
                    if (x != null) {
                        nc7Var5.j = x.w;
                        nc7Var5.k = x.h;
                    }
                    return nc7Var5;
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
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                if (nc7Var.b() && (photo = nc7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(nc7Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void D4(mm0 mm0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.w3 == null || mm0Var == null || (pageBlock = mm0Var.b) == null) {
            return;
        }
        boolean E3 = E3(pageBlock);
        TL_iv.PageBlock pageBlock2 = mm0Var.b;
        if (!E3) {
            nc7 C4 = C4(pageBlock2);
            if (C4 != null) {
                mm0Var.g = C4;
                return;
            }
            return;
        }
        ArrayList j3 = j3(pageBlock2);
        mm0Var.h = new ArrayList();
        if (j3 != null) {
            for (int i = 0; i < j3.size(); i++) {
                nc7 C42 = C4((TL_iv.PageBlock) j3.get(i));
                ArrayList arrayList = mm0Var.h;
                if (C42 == null) {
                    C42 = new nc7();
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
            ArrayList arrayList2 = this.x3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (nc7 nc7Var : U3((mm0) arrayList2.get(i))) {
                if (nc7Var.b() && (photo = nc7Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(nc7Var.g);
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
            mm0 mm0Var = (mm0) obj;
            boolean E3 = E3(mm0Var.b);
            TL_iv.PageBlock pageBlock = mm0Var.b;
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
                        nc7 C4 = C4(pageBlock2);
                        if (C4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(C4);
                        }
                    }
                    j3.clear();
                    j3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mm0Var.h = arrayList4;
                    arrayList2.add(mm0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                nc7 C42 = C4(pageBlock);
                if (C42 != null) {
                    mm0Var.g = C42;
                    arrayList2.add(mm0Var);
                }
            } else {
                arrayList2.add(mm0Var);
            }
        }
        return arrayList2;
    }

    public final void F2() {
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.h();
        }
        ArrayList arrayList = this.x3;
        SpannableStringBuilder g = pz9.g(arrayList);
        J2();
        arrayList.clear();
        HashMap hashMap = this.y3;
        hashMap.clear();
        this.w3 = null;
        Z2(arrayList, pz9.b(g), hashMap);
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.onContentChanged();
            iy9Var.R();
        }
    }

    public final void F4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.j3.m(i);
            if (m instanceof g2a) {
                g2a g2aVar = (g2a) m;
                yv9 authorEditText = (i2 == 1 && g2aVar.l()) ? g2aVar.getAuthorEditText() : g2aVar.getEditText();
                authorEditText.Q();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof t1a)) {
                if (m instanceof ev9) {
                    yv9 captionEditText = ((ev9) m).getCaptionEditText();
                    captionEditText.Q();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            t1a t1aVar = (t1a) m;
            yv9 m2 = t1aVar.m(i2);
            if (m2 == null) {
                m2 = t1aVar.m(0);
            }
            if (m2 != null) {
                m2.Q();
                m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
            }
        }
    }

    public final mm0 G2() {
        int i;
        mm0 H4;
        mm0 T2 = T2();
        if (T2 != null) {
            return T2;
        }
        xx9 xx9Var = this.z3;
        if (xx9Var == null || (i = xx9Var.p0) < 0 || (H4 = H4(i)) == null) {
            return null;
        }
        return H4;
    }

    public final void G4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof uu9) {
                uu9 uu9Var = (uu9) childAt;
                uu9Var.b.a(uu9Var.a, new dp9((Object) uu9Var, (byte) 2));
            }
        }
        invalidate();
    }

    public final void H2() {
        ArrayList arrayList;
        xx9 xx9Var = this.z3;
        int i = xx9Var.p0;
        int i2 = xx9Var.r0;
        int i3 = xx9Var.s0;
        if (Z1(i, i2, i3, xx9Var.u0, new String[]{""})) {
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
            arrayList = this.x3;
            if (max > i3) {
                break;
            }
            ArrayList arrayList3 = this.B4;
            if (max >= arrayList3.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList3.get(max);
            if (mm0Var.t == 0 && arrayList.indexOf(mm0Var) >= 0) {
                arrayList2.add(mm0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.y3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((mm0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        A2();
        Z3();
        A4();
        xx9Var.e(false);
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        post(new ex9(this, (mm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final mm0 H4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.B4;
        if (i < arrayList.size()) {
            return (mm0) arrayList.get(i);
        }
        return null;
    }

    public final boolean I2() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            xx9Var.e(false);
            return true;
        }
        if (this.u4 == null) {
            return false;
        }
        P2();
        return true;
    }

    public final void I4() {
        ArrayList arrayList = this.x3;
        arrayList.clear();
        arrayList.add(new mm0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.k3.O(false);
    }

    public final void J2() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null) {
            xx9Var.e(true);
        }
        P2();
        q3();
        IdentityHashMap identityHashMap = this.l4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((nz9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.m4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((jz9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean J3() {
        int i;
        mm0 H4;
        xx9 xx9Var = this.z3;
        return xx9Var != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0 && i >= 0 && i < this.B4.size() && xx9Var.q0 == 1 && xx9Var.t0 == 1 && (H4 = H4(i)) != null && g2a.n(H4.b);
    }

    public final View J4(int i) {
        if (i < 0) {
            return null;
        }
        return this.j3.m(i);
    }

    @Override // qsc
    public final boolean K1() {
        return this.f4;
    }

    public final int K2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.x3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (A3((mm0) arrayList.get(i3))) {
                i2++;
            } else if (((mm0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean K3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    mm0 mm0Var = (mm0) arrayList.get(i);
                    if (!mm0Var.i && !A3(mm0Var)) {
                        if (!mm0Var.k.isEmpty() || g2a.n(mm0Var.b)) {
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
        ArrayList arrayList = this.x3;
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w()) {
            mm0 T2 = T2();
            int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(H4(xx9Var.p0));
        int indexOf3 = arrayList.indexOf(H4(xx9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final yv9 L2(int i) {
        if (!A3(H4(i))) {
            return null;
        }
        View J4 = J4(i);
        if (J4 instanceof lv9) {
            return ((lv9) J4).getEditText();
        }
        return null;
    }

    public final boolean L3() {
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            int i = xx9Var.p0;
            int i2 = xx9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mm0 H4 = H4(i);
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
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            if (O3()) {
                int i = xx9Var.p0;
                int i2 = xx9Var.q0;
                int i3 = xx9Var.t0;
                int i4 = xx9Var.r0;
                int i5 = xx9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    yv9 X4 = X4(i, i6);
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
                yv9 L2 = L2(xx9Var.p0);
                if (L2 != null && Math.max(0, Math.min(Math.min(xx9Var.r0, xx9Var.u0), L2.length())) < Math.max(0, Math.min(Math.max(xx9Var.r0, xx9Var.u0), L2.length()))) {
                    return true;
                }
            } else if (z3()) {
                yv9 v2 = v2(xx9Var.p0);
                if (v2 != null) {
                    int i9 = xx9Var.r0;
                    int i10 = xx9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), v2.length())) < Math.max(0, Math.min(Math.max(i9, i10), v2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean J3 = J3();
                int i11 = xx9Var.p0;
                if (J3) {
                    yv9 r4 = r4(i11);
                    if (r4 != null) {
                        int i12 = xx9Var.r0;
                        int i13 = xx9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), r4.length())) < Math.max(0, Math.min(Math.max(i12, i13), r4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = xx9Var.s0;
                    int i15 = xx9Var.r0;
                    int i16 = xx9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.B4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            mm0 H4 = H4(i17);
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

    @Override // qsc
    public final void M1() {
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int x;
        int h;
        int max;
        int max2;
        if (B3()) {
            yv9 L2 = L2(i2);
            return (L2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), L2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), L2.length()))) || (L2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!J3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                mm0 H4 = H4(i6);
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
                            g2a x2 = x2(i6);
                            if (x2 != null ? (x2.getStyleDelegate().c(max3, max4) & i) != 0 : i2a.i(max3, max4, i, g2a.z(H4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        yv9 r4 = r4(i2);
        if (r4 == null || (x = le9.x(i3, i5, (length = r4.length()), 0)) >= (h = le9.h(i3, i5, length, 0)) || (r4.c(x, h) & i) == 0) {
        }
    }

    public final int[] M4() {
        xx9 xx9Var = this.z3;
        if (xx9Var == null) {
            return null;
        }
        int i = xx9Var.p0;
        int i2 = xx9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        mm0 H4 = H4(i);
        mm0 H42 = H4(i2);
        if (H4 == null || H42 == null) {
            return null;
        }
        ArrayList arrayList = this.x3;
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

    @Override // qsc
    public final void N1() {
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.K();
        }
        G4();
    }

    public final boolean N3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            yv9 X4 = X4(i2, i7);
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

    public final void N4(yv9 yv9Var) {
        yv9Var.g2 = this.v3;
        yv9Var.E(new la2(this, (byte) 4));
    }

    @Override // qsc
    public final void O1(co9 co9Var) {
        iy9 iy9Var = this.t3;
        if (iy9Var == null || co9Var == null) {
            return;
        }
        View view = co9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.f4 = iy9Var.b(view.getHeight() + r1[1]);
    }

    public final boolean O3() {
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w()) {
            return false;
        }
        int i = xx9Var.p0;
        int i2 = xx9Var.s0;
        mm0 H4 = H4(i);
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
    /* JADX WARN: Removed duplicated region for block: B:244:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x056d  */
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
    public final void O4(t1a t1aVar) {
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
        y56 y56Var;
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
        final byte b;
        final ?? r6;
        int i19;
        int i20;
        HashSet hashSet3;
        Iterator<TL_iv.pageTableCell> it5;
        boolean equals;
        final t1a t1aVar2 = t1aVar;
        final k1c model = t1aVar2.getModel();
        LinkedHashSet linkedHashSet = t1aVar2.L;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = t1aVar2.getSelectedCells();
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
                    int o = k1c.o(pagetablecell);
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
                        if (k1c.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= ep7.s1(this.r3).q4.n0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                y56Var = this.v4;
                                                i8 = i;
                                                if (y56Var != null) {
                                                    this.v4 = null;
                                                    y56Var.v();
                                                }
                                                M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout Z42 = Z4(t1aVar2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                Z42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                                                    Z4 = Z42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    Z4 = Z4(t1aVar2, z7);
                                                    r1 = z7;
                                                }
                                                final y56 Q = this.t3.Q(Z4);
                                                Q.s = (short) 0;
                                                Q.t = false;
                                                Q.r0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(cm.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                nk4.u(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = j6c.s6;
                                                f6c f6cVar = this.s3;
                                                m7c.X(textView, i33, f6cVar);
                                                linearLayout.addView(textView, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, zdf.r(-2, -2, 17));
                                                pw9 pw9Var = new pw9(R.drawable.iv_align_horiz_left, f6cVar, getContext());
                                                pw9Var.e = (byte) 4;
                                                pw9Var.updateColors();
                                                pw9Var.b();
                                                int i34 = j6c.A8;
                                                pw9Var.c(i34);
                                                linearLayout2.addView(pw9Var, zdf.o(32, 32));
                                                pw9 pw9Var2 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar, getContext());
                                                pw9Var2.e = (byte) 4;
                                                pw9Var2.updateColors();
                                                pw9Var2.b();
                                                pw9Var2.c(i34);
                                                linearLayout2.addView(pw9Var2, zdf.o(32, 32));
                                                pw9 pw9Var3 = new pw9(R.drawable.iv_align_horiz_right, f6cVar, getContext());
                                                pw9Var3.e = (byte) 4;
                                                pw9Var3.updateColors();
                                                pw9Var3.b();
                                                pw9Var3.c(i34);
                                                final pw9[] pw9VarArr = {pw9Var, pw9Var2, pw9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(pw9Var3, zdf.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), zdf.o(8, 0));
                                                pw9 pw9Var4 = new pw9(R.drawable.iv_align_vert_top, f6cVar, getContext());
                                                pw9Var4.e = (byte) 4;
                                                pw9Var4.updateColors();
                                                pw9Var4.b();
                                                pw9Var4.c(i34);
                                                linearLayout2.addView(pw9Var4, zdf.o(32, 32));
                                                pw9 pw9Var5 = new pw9(R.drawable.iv_align_vert_middle, f6cVar, getContext());
                                                pw9Var5.e = (byte) 4;
                                                pw9Var5.updateColors();
                                                pw9Var5.b();
                                                pw9Var5.c(i34);
                                                linearLayout2.addView(pw9Var5, zdf.o(32, 32));
                                                pw9 pw9Var6 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar, getContext());
                                                pw9Var6.e = (byte) 4;
                                                pw9Var6.updateColors();
                                                pw9Var6.b();
                                                pw9Var6.c(i34);
                                                final pw9[] pw9VarArr2 = {pw9Var4, pw9Var5, pw9Var6};
                                                linearLayout2.addView(pw9Var6, zdf.o(32, 32));
                                                Q.q(linearLayout);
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
                                                    pw9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    pw9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b3 = 0;
                                                    pw9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: bx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b4 = b3;
                                                            pw9[] pw9VarArr3 = pw9VarArr;
                                                            int i37 = i16;
                                                            t1a t1aVar3 = t1aVar2;
                                                            switch (b4) {
                                                                case 0:
                                                                    v1a v1aVar = t1aVar3.w;
                                                                    Iterator it9 = t1aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        k1c.k(pagetablecell4, i37);
                                                                        w1a m = v1aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    v1aVar.invalidate();
                                                                    rx9 rx9Var = t1aVar3.I;
                                                                    if (rx9Var != null && t1aVar3.a != null) {
                                                                        rx9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        pw9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    v1a v1aVar2 = t1aVar3.w;
                                                                    Iterator it10 = t1aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        k1c.m(pagetablecell5, i37);
                                                                        w1a m2 = v1aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    v1aVar2.invalidate();
                                                                    rx9 rx9Var2 = t1aVar3.I;
                                                                    if (rx9Var2 != null && t1aVar3.a != null) {
                                                                        rx9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        pw9VarArr3[i39].setSelected(i39 == i37);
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
                                                    pw9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: bx9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b42 = b4;
                                                            pw9[] pw9VarArr3 = pw9VarArr2;
                                                            int i37 = i17;
                                                            t1a t1aVar3 = t1aVar2;
                                                            switch (b42) {
                                                                case 0:
                                                                    v1a v1aVar = t1aVar3.w;
                                                                    Iterator it9 = t1aVar3.L.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        k1c.k(pagetablecell4, i37);
                                                                        w1a m = v1aVar.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    v1aVar.invalidate();
                                                                    rx9 rx9Var = t1aVar3.I;
                                                                    if (rx9Var != null && t1aVar3.a != null) {
                                                                        rx9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        pw9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    v1a v1aVar2 = t1aVar3.w;
                                                                    Iterator it10 = t1aVar3.L.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        k1c.m(pagetablecell5, i37);
                                                                        w1a m2 = v1aVar2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    v1aVar2.invalidate();
                                                                    rx9 rx9Var2 = t1aVar3.I;
                                                                    if (rx9Var2 != null && t1aVar3.a != null) {
                                                                        rx9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        pw9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                Q.o(true);
                                                Q.j0 = v18.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = on6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = on6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = on6.M0(i18, str);
                                                    }
                                                    Q.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b5 = 2;
                                                        Q.b(R.drawable.iv_table_merge, on6.M0(2131753985, null), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b6 = k1cVar2.b(pagetablecell8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 == 0) {
                                                        b = 3;
                                                        Q.b(R.drawable.iv_table_unmerge, on6.M0(2131753977, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b6;
                                                                ArrayList arrayList;
                                                                byte b7 = b;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b6 = k1cVar2.b(pagetablecell8)) >= 0 && b6 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b6).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        b = 3;
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        Q.b(R.drawable.iv_table_insert_left, on6.M0(2131753995, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b7 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b7) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        Q.b(R.drawable.iv_table_insert_right, on6.M0(2131753994, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b8 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b8));
                                                                                i37 = Math.min(i37, b8);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        Q.b(R.drawable.iv_table_insert_top, on6.M0(2131753997, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b9 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b9; i44 < b9 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        Q.b(R.drawable.iv_table_insert_bottom, on6.M0(2131753996, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b10 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = on6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b11 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b11, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r6 = 1;
                                                        Q.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r6 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        Q.b(R.drawable.iv_table_remove, on6.M0(2131754020, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b112, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                    }
                                                    if (z5) {
                                                        Q.b(R.drawable.iv_table_remove, on6.M0(2131754019, str2), new Runnable(this) { // from class: cx9
                                                            public final /* synthetic */ ky9 b;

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
                                                                ky9 ky9Var;
                                                                boolean z10;
                                                                int b62;
                                                                ArrayList arrayList;
                                                                byte b72 = r6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                t1a t1aVar3 = t1aVar2;
                                                                ky9 ky9Var2 = this.b;
                                                                switch (b72) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = t1aVar3.L;
                                                                        if (t1aVar3.J == null || linkedHashSet2.isEmpty()) {
                                                                            ky9Var = ky9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b82 = t1aVar3.J.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b82));
                                                                                i37 = Math.min(i37, b82);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            k1c k1cVar = t1aVar3.J;
                                                                            k1cVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                ky9Var = ky9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[k1cVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < k1cVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[k1cVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < k1cVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    k1cVar.a.rows.clear();
                                                                                    k1cVar.i();
                                                                                    ky9Var = ky9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = k1cVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b92 = k1cVar.b(pagetablecell4);
                                                                                        int a2 = k1cVar.a(pagetablecell4);
                                                                                        int o2 = k1c.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        ky9 ky9Var3 = ky9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b92; i44 < b92 + o2 && i44 < k1cVar.b; i44++) {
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
                                                                                        ky9Var2 = ky9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    ky9Var = ky9Var2;
                                                                                    k1cVar.j(identityHashMap, i38);
                                                                                    k1cVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z10) {
                                                                                t1aVar3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        ky9Var.P2();
                                                                        break;
                                                                    case 1:
                                                                        mm0 row = t1aVar3.getRow();
                                                                        ky9Var2.P2();
                                                                        if (row != null) {
                                                                            xw9 xw9Var = ky9Var2.V3;
                                                                            if (xw9Var != null) {
                                                                                xw9Var.d();
                                                                            }
                                                                            ky9Var2.z4(row);
                                                                            xw9 xw9Var2 = ky9Var2.V3;
                                                                            if (xw9Var2 != null) {
                                                                                xw9Var2.h();
                                                                            }
                                                                            iy9 iy9Var = ky9Var2.t3;
                                                                            if (iy9Var != null) {
                                                                                iy9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = t1aVar3.L;
                                                                        if (t1aVar3.J != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, t1aVar3.J.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, t1aVar3.J.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                k1c k1cVar2 = t1aVar3.J;
                                                                                TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b102 = k1cVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = k1cVar2.a(pagetablecell6);
                                                                                        int o3 = k1c.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < k1cVar2.b && i53 < k1cVar2.c) {
                                                                                                    hashSet9.add(k1cVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new i11(k1cVar2, (byte) 11));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = k1c.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = k1cVar2.d[i47][i48];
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
                                                                                            k1c.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b62 = k1cVar2.b(pagetablecell8)) >= 0 && b62 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b62).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            k1cVar2.i();
                                                                                            t1aVar3.x();
                                                                                            t1aVar3.w.invalidate();
                                                                                            t1aVar3.s(i45, i46);
                                                                                            t1aVar3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (k1c.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b112 = t1aVar3.J.b(pagetablecell9);
                                                                            int a4 = t1aVar3.J.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (t1aVar3.J.p(pagetablecell9)) {
                                                                                t1aVar3.x();
                                                                                t1aVar3.w.invalidate();
                                                                                t1aVar3.s(b112, a4);
                                                                                t1aVar3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 4:
                                                                        t1aVar3.h(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 5:
                                                                        t1aVar3.h(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 6:
                                                                        t1aVar3.k(true);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    case 7:
                                                                        t1aVar3.k(false);
                                                                        ky9Var2.P2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = t1aVar3.L;
                                                                        if (t1aVar3.J != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = t1aVar3.J.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            k1c k1cVar3 = t1aVar3.J;
                                                                            k1cVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[k1cVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < k1cVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[k1cVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < k1cVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    k1cVar3.a.rows.clear();
                                                                                    k1cVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = k1cVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b12 = k1cVar3.b(pagetablecell10);
                                                                                        int a6 = k1cVar3.a(pagetablecell10);
                                                                                        int o4 = k1c.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < k1cVar3.c; i67++) {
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
                                                                                    k1cVar3.j(identityHashMap2, k1cVar3.b);
                                                                                    k1cVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            t1aVar3.x();
                                                                            if (z11) {
                                                                                t1aVar3.s(0, i37);
                                                                            }
                                                                        }
                                                                        ky9Var2.P2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r6);
                                                        Q.o(r6);
                                                        final byte b12 = 0;
                                                        Q.h(new Runnable() { // from class: dx9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                c8[] c8VarArr = r4;
                                                                t1a t1aVar3 = t1aVar2;
                                                                k1c k1cVar = model;
                                                                y56 y56Var2 = Q;
                                                                switch (b13) {
                                                                    case 0:
                                                                        y56Var2.G0 = true;
                                                                        boolean z10 = !k1cVar.a.bordered;
                                                                        k1c k1cVar2 = t1aVar3.J;
                                                                        if (k1cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                t1aVar3.w.invalidate();
                                                                                rx9 rx9Var = t1aVar3.I;
                                                                                if (rx9Var != null && t1aVar3.a != null) {
                                                                                    rx9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        y56Var2.G0 = true;
                                                                        boolean z11 = !k1cVar.a.compact;
                                                                        k1c k1cVar3 = t1aVar3.J;
                                                                        if (k1cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = k1cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                v1a v1aVar = t1aVar3.w;
                                                                                if (v1aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < v1aVar.getChildCount(); i37++) {
                                                                                        View childAt = v1aVar.getChildAt(i37);
                                                                                        if (childAt instanceof w1a) {
                                                                                            ((w1a) childAt).setCompact(v1aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    v1aVar.requestLayout();
                                                                                    v1aVar.invalidate();
                                                                                }
                                                                                t1aVar3.x.requestLayout();
                                                                                t1aVar3.requestLayout();
                                                                                rx9 rx9Var2 = t1aVar3.I;
                                                                                if (rx9Var2 != null && t1aVar3.a != null) {
                                                                                    rx9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, on6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        t1aVar2 = t1aVar;
                                                        Q.h(new Runnable() { // from class: dx9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                c8[] c8VarArr = r4;
                                                                t1a t1aVar3 = t1aVar2;
                                                                k1c k1cVar = model;
                                                                y56 y56Var2 = Q;
                                                                switch (b132) {
                                                                    case 0:
                                                                        y56Var2.G0 = true;
                                                                        boolean z10 = !k1cVar.a.bordered;
                                                                        k1c k1cVar2 = t1aVar3.J;
                                                                        if (k1cVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = k1cVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                t1aVar3.w.invalidate();
                                                                                rx9 rx9Var = t1aVar3.I;
                                                                                if (rx9Var != null && t1aVar3.a != null) {
                                                                                    rx9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        y56Var2.G0 = true;
                                                                        boolean z11 = !k1cVar.a.compact;
                                                                        k1c k1cVar3 = t1aVar3.J;
                                                                        if (k1cVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = k1cVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                v1a v1aVar = t1aVar3.w;
                                                                                if (v1aVar.a != null) {
                                                                                    for (int i37 = 0; i37 < v1aVar.getChildCount(); i37++) {
                                                                                        View childAt = v1aVar.getChildAt(i37);
                                                                                        if (childAt instanceof w1a) {
                                                                                            ((w1a) childAt).setCompact(v1aVar.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    v1aVar.requestLayout();
                                                                                    v1aVar.invalidate();
                                                                                }
                                                                                t1aVar3.x.requestLayout();
                                                                                t1aVar3.requestLayout();
                                                                                rx9 rx9Var2 = t1aVar3.I;
                                                                                if (rx9Var2 != null && t1aVar3.a != null) {
                                                                                    rx9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        c8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, on6.M0(2131753975, str2), pageblocktable.compact);
                                                        final c8[] c8VarArr = {Q.B(), Q.B()};
                                                    }
                                                    Q.p = new es9(this, Q, t1aVar2, b);
                                                    this.v4 = Q;
                                                    Q.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                Q.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                                                if (i8 == 0) {
                                                }
                                                if (i10 == 0) {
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
                                                Q.p = new es9(this, Q, t1aVar2, b);
                                                this.v4 = Q;
                                                Q.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        y56Var = this.v4;
                                        i8 = i;
                                        if (y56Var != null) {
                                        }
                                        M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout Z422 = Z4(t1aVar2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        Z422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                                        }
                                        final y56 Q2 = this.t3.Q(Z4);
                                        Q2.s = (short) 0;
                                        Q2.t = false;
                                        Q2.r0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(cm.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        nk4.u(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = j6c.s6;
                                        f6c f6cVar2 = this.s3;
                                        m7c.X(textView2, i332, f6cVar2);
                                        linearLayout3.addView(textView2, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, zdf.r(-2, -2, 17));
                                        pw9 pw9Var7 = new pw9(R.drawable.iv_align_horiz_left, f6cVar2, getContext());
                                        pw9Var7.e = (byte) 4;
                                        pw9Var7.updateColors();
                                        pw9Var7.b();
                                        int i342 = j6c.A8;
                                        pw9Var7.c(i342);
                                        linearLayout22.addView(pw9Var7, zdf.o(32, 32));
                                        pw9 pw9Var22 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar2, getContext());
                                        pw9Var22.e = (byte) 4;
                                        pw9Var22.updateColors();
                                        pw9Var22.b();
                                        pw9Var22.c(i342);
                                        linearLayout22.addView(pw9Var22, zdf.o(32, 32));
                                        pw9 pw9Var32 = new pw9(R.drawable.iv_align_horiz_right, f6cVar2, getContext());
                                        pw9Var32.e = (byte) 4;
                                        pw9Var32.updateColors();
                                        pw9Var32.b();
                                        pw9Var32.c(i342);
                                        final pw9[] pw9VarArr3 = {pw9Var7, pw9Var22, pw9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(pw9Var32, zdf.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), zdf.o(8, 0));
                                        pw9 pw9Var42 = new pw9(R.drawable.iv_align_vert_top, f6cVar2, getContext());
                                        pw9Var42.e = (byte) 4;
                                        pw9Var42.updateColors();
                                        pw9Var42.b();
                                        pw9Var42.c(i342);
                                        linearLayout22.addView(pw9Var42, zdf.o(32, 32));
                                        pw9 pw9Var52 = new pw9(R.drawable.iv_align_vert_middle, f6cVar2, getContext());
                                        pw9Var52.e = (byte) 4;
                                        pw9Var52.updateColors();
                                        pw9Var52.b();
                                        pw9Var52.c(i342);
                                        linearLayout22.addView(pw9Var52, zdf.o(32, 32));
                                        pw9 pw9Var62 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar2, getContext());
                                        pw9Var62.e = (byte) 4;
                                        pw9Var62.updateColors();
                                        pw9Var62.b();
                                        pw9Var62.c(i342);
                                        final pw9[] pw9VarArr22 = {pw9Var42, pw9Var52, pw9Var62};
                                        linearLayout22.addView(pw9Var62, zdf.o(32, 32));
                                        Q2.q(linearLayout3);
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
                                        Q2.o(true);
                                        Q2.j0 = v18.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        Q2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                                        if (i8 == 0) {
                                        }
                                        if (i10 == 0) {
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
                                        Q2.p = new es9(this, Q2, t1aVar2, b);
                                        this.v4 = Q2;
                                        Q2.c0();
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
                                y56Var = this.v4;
                                i8 = i;
                                if (y56Var != null) {
                                }
                                M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout Z4222 = Z4(t1aVar2, false);
                                i9 = i5;
                                iArr = new int[2];
                                Z4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                                }
                                final y56 Q22 = this.t3.Q(Z4);
                                Q22.s = (short) 0;
                                Q22.t = false;
                                Q22.r0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(cm.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                nk4.u(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = j6c.s6;
                                f6c f6cVar22 = this.s3;
                                m7c.X(textView22, i3322, f6cVar22);
                                linearLayout32.addView(textView22, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, zdf.r(-2, -2, 17));
                                pw9 pw9Var72 = new pw9(R.drawable.iv_align_horiz_left, f6cVar22, getContext());
                                pw9Var72.e = (byte) 4;
                                pw9Var72.updateColors();
                                pw9Var72.b();
                                int i3422 = j6c.A8;
                                pw9Var72.c(i3422);
                                linearLayout222.addView(pw9Var72, zdf.o(32, 32));
                                pw9 pw9Var222 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar22, getContext());
                                pw9Var222.e = (byte) 4;
                                pw9Var222.updateColors();
                                pw9Var222.b();
                                pw9Var222.c(i3422);
                                linearLayout222.addView(pw9Var222, zdf.o(32, 32));
                                pw9 pw9Var322 = new pw9(R.drawable.iv_align_horiz_right, f6cVar22, getContext());
                                pw9Var322.e = (byte) 4;
                                pw9Var322.updateColors();
                                pw9Var322.b();
                                pw9Var322.c(i3422);
                                final pw9[] pw9VarArr32 = {pw9Var72, pw9Var222, pw9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(pw9Var322, zdf.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), zdf.o(8, 0));
                                pw9 pw9Var422 = new pw9(R.drawable.iv_align_vert_top, f6cVar22, getContext());
                                pw9Var422.e = (byte) 4;
                                pw9Var422.updateColors();
                                pw9Var422.b();
                                pw9Var422.c(i3422);
                                linearLayout222.addView(pw9Var422, zdf.o(32, 32));
                                pw9 pw9Var522 = new pw9(R.drawable.iv_align_vert_middle, f6cVar22, getContext());
                                pw9Var522.e = (byte) 4;
                                pw9Var522.updateColors();
                                pw9Var522.b();
                                pw9Var522.c(i3422);
                                linearLayout222.addView(pw9Var522, zdf.o(32, 32));
                                pw9 pw9Var622 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar22, getContext());
                                pw9Var622.e = (byte) 4;
                                pw9Var622.updateColors();
                                pw9Var622.b();
                                pw9Var622.c(i3422);
                                final pw9[] pw9VarArr222 = {pw9Var422, pw9Var522, pw9Var622};
                                linearLayout222.addView(pw9Var622, zdf.o(32, 32));
                                Q22.q(linearLayout32);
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
                                Q22.o(true);
                                Q22.j0 = v18.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                Q22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                                if (i8 == 0) {
                                }
                                if (i10 == 0) {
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
                                Q22.p = new es9(this, Q22, t1aVar2, b);
                                this.v4 = Q22;
                                Q22.c0();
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
                            y56Var = this.v4;
                            i8 = i;
                            if (y56Var != null) {
                            }
                            M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout Z42222 = Z4(t1aVar2, false);
                            i9 = i5;
                            iArr = new int[2];
                            Z42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                            }
                            final y56 Q222 = this.t3.Q(Z4);
                            Q222.s = (short) 0;
                            Q222.t = false;
                            Q222.r0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(cm.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            nk4.u(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = j6c.s6;
                            f6c f6cVar222 = this.s3;
                            m7c.X(textView222, i33222, f6cVar222);
                            linearLayout322.addView(textView222, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, zdf.r(-2, -2, 17));
                            pw9 pw9Var722 = new pw9(R.drawable.iv_align_horiz_left, f6cVar222, getContext());
                            pw9Var722.e = (byte) 4;
                            pw9Var722.updateColors();
                            pw9Var722.b();
                            int i34222 = j6c.A8;
                            pw9Var722.c(i34222);
                            linearLayout2222.addView(pw9Var722, zdf.o(32, 32));
                            pw9 pw9Var2222 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar222, getContext());
                            pw9Var2222.e = (byte) 4;
                            pw9Var2222.updateColors();
                            pw9Var2222.b();
                            pw9Var2222.c(i34222);
                            linearLayout2222.addView(pw9Var2222, zdf.o(32, 32));
                            pw9 pw9Var3222 = new pw9(R.drawable.iv_align_horiz_right, f6cVar222, getContext());
                            pw9Var3222.e = (byte) 4;
                            pw9Var3222.updateColors();
                            pw9Var3222.b();
                            pw9Var3222.c(i34222);
                            final pw9[] pw9VarArr322 = {pw9Var722, pw9Var2222, pw9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(pw9Var3222, zdf.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), zdf.o(8, 0));
                            pw9 pw9Var4222 = new pw9(R.drawable.iv_align_vert_top, f6cVar222, getContext());
                            pw9Var4222.e = (byte) 4;
                            pw9Var4222.updateColors();
                            pw9Var4222.b();
                            pw9Var4222.c(i34222);
                            linearLayout2222.addView(pw9Var4222, zdf.o(32, 32));
                            pw9 pw9Var5222 = new pw9(R.drawable.iv_align_vert_middle, f6cVar222, getContext());
                            pw9Var5222.e = (byte) 4;
                            pw9Var5222.updateColors();
                            pw9Var5222.b();
                            pw9Var5222.c(i34222);
                            linearLayout2222.addView(pw9Var5222, zdf.o(32, 32));
                            pw9 pw9Var6222 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar222, getContext());
                            pw9Var6222.e = (byte) 4;
                            pw9Var6222.updateColors();
                            pw9Var6222.b();
                            pw9Var6222.c(i34222);
                            final pw9[] pw9VarArr2222 = {pw9Var4222, pw9Var5222, pw9Var6222};
                            linearLayout2222.addView(pw9Var6222, zdf.o(32, 32));
                            Q222.q(linearLayout322);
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
                            Q222.o(true);
                            Q222.j0 = v18.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            Q222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                            if (i8 == 0) {
                            }
                            if (i10 == 0) {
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
                            Q222.p = new es9(this, Q222, t1aVar2, b);
                            this.v4 = Q222;
                            Q222.c0();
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
                        y56Var = this.v4;
                        i8 = i;
                        if (y56Var != null) {
                        }
                        M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout Z422222 = Z4(t1aVar2, false);
                        i9 = i5;
                        iArr = new int[2];
                        Z422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                        }
                        final y56 Q2222 = this.t3.Q(Z4);
                        Q2222.s = (short) 0;
                        Q2222.t = false;
                        Q2222.r0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(cm.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        nk4.u(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = j6c.s6;
                        f6c f6cVar2222 = this.s3;
                        m7c.X(textView2222, i332222, f6cVar2222);
                        linearLayout3222.addView(textView2222, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, zdf.r(-2, -2, 17));
                        pw9 pw9Var7222 = new pw9(R.drawable.iv_align_horiz_left, f6cVar2222, getContext());
                        pw9Var7222.e = (byte) 4;
                        pw9Var7222.updateColors();
                        pw9Var7222.b();
                        int i342222 = j6c.A8;
                        pw9Var7222.c(i342222);
                        linearLayout22222.addView(pw9Var7222, zdf.o(32, 32));
                        pw9 pw9Var22222 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar2222, getContext());
                        pw9Var22222.e = (byte) 4;
                        pw9Var22222.updateColors();
                        pw9Var22222.b();
                        pw9Var22222.c(i342222);
                        linearLayout22222.addView(pw9Var22222, zdf.o(32, 32));
                        pw9 pw9Var32222 = new pw9(R.drawable.iv_align_horiz_right, f6cVar2222, getContext());
                        pw9Var32222.e = (byte) 4;
                        pw9Var32222.updateColors();
                        pw9Var32222.b();
                        pw9Var32222.c(i342222);
                        final pw9[] pw9VarArr3222 = {pw9Var7222, pw9Var22222, pw9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(pw9Var32222, zdf.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), zdf.o(8, 0));
                        pw9 pw9Var42222 = new pw9(R.drawable.iv_align_vert_top, f6cVar2222, getContext());
                        pw9Var42222.e = (byte) 4;
                        pw9Var42222.updateColors();
                        pw9Var42222.b();
                        pw9Var42222.c(i342222);
                        linearLayout22222.addView(pw9Var42222, zdf.o(32, 32));
                        pw9 pw9Var52222 = new pw9(R.drawable.iv_align_vert_middle, f6cVar2222, getContext());
                        pw9Var52222.e = (byte) 4;
                        pw9Var52222.updateColors();
                        pw9Var52222.b();
                        pw9Var52222.c(i342222);
                        linearLayout22222.addView(pw9Var52222, zdf.o(32, 32));
                        pw9 pw9Var62222 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar2222, getContext());
                        pw9Var62222.e = (byte) 4;
                        pw9Var62222.updateColors();
                        pw9Var62222.b();
                        pw9Var62222.c(i342222);
                        final pw9[] pw9VarArr22222 = {pw9Var42222, pw9Var52222, pw9Var62222};
                        linearLayout22222.addView(pw9Var62222, zdf.o(32, 32));
                        Q2222.q(linearLayout3222);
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
                        Q2222.o(true);
                        Q2222.j0 = v18.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        Q2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                        if (i8 == 0) {
                        }
                        if (i10 == 0) {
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
                        Q2222.p = new es9(this, Q2222, t1aVar2, b);
                        this.v4 = Q2222;
                        Q2222.c0();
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
                    y56Var = this.v4;
                    i8 = i;
                    if (y56Var != null) {
                    }
                    M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout Z4222222 = Z4(t1aVar2, false);
                    i9 = i5;
                    iArr = new int[2];
                    Z4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
                    }
                    final y56 Q22222 = this.t3.Q(Z4);
                    Q22222.s = (short) 0;
                    Q22222.t = false;
                    Q22222.r0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(cm.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    nk4.u(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = j6c.s6;
                    f6c f6cVar22222 = this.s3;
                    m7c.X(textView22222, i3322222, f6cVar22222);
                    linearLayout32222.addView(textView22222, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, zdf.r(-2, -2, 17));
                    pw9 pw9Var72222 = new pw9(R.drawable.iv_align_horiz_left, f6cVar22222, getContext());
                    pw9Var72222.e = (byte) 4;
                    pw9Var72222.updateColors();
                    pw9Var72222.b();
                    int i3422222 = j6c.A8;
                    pw9Var72222.c(i3422222);
                    linearLayout222222.addView(pw9Var72222, zdf.o(32, 32));
                    pw9 pw9Var222222 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar22222, getContext());
                    pw9Var222222.e = (byte) 4;
                    pw9Var222222.updateColors();
                    pw9Var222222.b();
                    pw9Var222222.c(i3422222);
                    linearLayout222222.addView(pw9Var222222, zdf.o(32, 32));
                    pw9 pw9Var322222 = new pw9(R.drawable.iv_align_horiz_right, f6cVar22222, getContext());
                    pw9Var322222.e = (byte) 4;
                    pw9Var322222.updateColors();
                    pw9Var322222.b();
                    pw9Var322222.c(i3422222);
                    final pw9[] pw9VarArr32222 = {pw9Var72222, pw9Var222222, pw9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(pw9Var322222, zdf.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), zdf.o(8, 0));
                    pw9 pw9Var422222 = new pw9(R.drawable.iv_align_vert_top, f6cVar22222, getContext());
                    pw9Var422222.e = (byte) 4;
                    pw9Var422222.updateColors();
                    pw9Var422222.b();
                    pw9Var422222.c(i3422222);
                    linearLayout222222.addView(pw9Var422222, zdf.o(32, 32));
                    pw9 pw9Var522222 = new pw9(R.drawable.iv_align_vert_middle, f6cVar22222, getContext());
                    pw9Var522222.e = (byte) 4;
                    pw9Var522222.updateColors();
                    pw9Var522222.b();
                    pw9Var522222.c(i3422222);
                    linearLayout222222.addView(pw9Var522222, zdf.o(32, 32));
                    pw9 pw9Var622222 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar22222, getContext());
                    pw9Var622222.e = (byte) 4;
                    pw9Var622222.updateColors();
                    pw9Var622222.b();
                    pw9Var622222.c(i3422222);
                    final pw9[] pw9VarArr222222 = {pw9Var422222, pw9Var522222, pw9Var622222};
                    linearLayout222222.addView(pw9Var622222, zdf.o(32, 32));
                    Q22222.q(linearLayout32222);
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
                    Q22222.o(true);
                    Q22222.j0 = v18.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    Q22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
                    if (i8 == 0) {
                    }
                    if (i10 == 0) {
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
                    Q22222.p = new es9(this, Q22222, t1aVar2, b);
                    this.v4 = Q22222;
                    Q22222.c0();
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
            y56Var = this.v4;
            i8 = i;
            if (y56Var != null) {
            }
            M = cm.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout Z42222222 = Z4(t1aVar2, false);
            i9 = i5;
            iArr = new int[2];
            Z42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - cm.M(8.0f) >= cm.M(8.0f) + cm.m) {
            }
            final y56 Q222222 = this.t3.Q(Z4);
            Q222222.s = (short) 0;
            Q222222.t = false;
            Q222222.r0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(cm.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            nk4.u(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = j6c.s6;
            f6c f6cVar222222 = this.s3;
            m7c.X(textView222222, i33222222, f6cVar222222);
            linearLayout322222.addView(textView222222, zdf.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, zdf.r(-2, -2, 17));
            pw9 pw9Var722222 = new pw9(R.drawable.iv_align_horiz_left, f6cVar222222, getContext());
            pw9Var722222.e = (byte) 4;
            pw9Var722222.updateColors();
            pw9Var722222.b();
            int i34222222 = j6c.A8;
            pw9Var722222.c(i34222222);
            linearLayout2222222.addView(pw9Var722222, zdf.o(32, 32));
            pw9 pw9Var2222222 = new pw9(R.drawable.iv_align_horiz_middle, f6cVar222222, getContext());
            pw9Var2222222.e = (byte) 4;
            pw9Var2222222.updateColors();
            pw9Var2222222.b();
            pw9Var2222222.c(i34222222);
            linearLayout2222222.addView(pw9Var2222222, zdf.o(32, 32));
            pw9 pw9Var3222222 = new pw9(R.drawable.iv_align_horiz_right, f6cVar222222, getContext());
            pw9Var3222222.e = (byte) 4;
            pw9Var3222222.updateColors();
            pw9Var3222222.b();
            pw9Var3222222.c(i34222222);
            final pw9[] pw9VarArr322222 = {pw9Var722222, pw9Var2222222, pw9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(pw9Var3222222, zdf.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), zdf.o(8, 0));
            pw9 pw9Var4222222 = new pw9(R.drawable.iv_align_vert_top, f6cVar222222, getContext());
            pw9Var4222222.e = (byte) 4;
            pw9Var4222222.updateColors();
            pw9Var4222222.b();
            pw9Var4222222.c(i34222222);
            linearLayout2222222.addView(pw9Var4222222, zdf.o(32, 32));
            pw9 pw9Var5222222 = new pw9(R.drawable.iv_align_vert_middle, f6cVar222222, getContext());
            pw9Var5222222.e = (byte) 4;
            pw9Var5222222.updateColors();
            pw9Var5222222.b();
            pw9Var5222222.c(i34222222);
            linearLayout2222222.addView(pw9Var5222222, zdf.o(32, 32));
            pw9 pw9Var6222222 = new pw9(R.drawable.iv_align_vert_bottom, f6cVar222222, getContext());
            pw9Var6222222.e = (byte) 4;
            pw9Var6222222.updateColors();
            pw9Var6222222.b();
            pw9Var6222222.c(i34222222);
            final pw9[] pw9VarArr2222222 = {pw9Var4222222, pw9Var5222222, pw9Var6222222};
            linearLayout2222222.addView(pw9Var6222222, zdf.o(32, 32));
            Q222222.q(linearLayout322222);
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
            Q222222.o(true);
            Q222222.j0 = v18.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            Q222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new w37((Object) this, (Object) t1aVar2, z6, (byte) 19), false);
            if (i8 == 0) {
            }
            if (i10 == 0) {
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
            Q222222.p = new es9(this, Q222222, t1aVar2, b);
            this.v4 = Q222222;
            Q222222.c0();
        }
    }

    @Override // qsc
    public final void P1(co9 co9Var) {
        mm0 mm0Var = this.e4;
        this.e4 = null;
        this.f4 = false;
        if (mm0Var == null) {
            if (co9Var != null) {
                View view = co9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        z4(mm0Var);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.onContentChanged();
        }
    }

    public final void P2() {
        if (this.N3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.N3 = false;
        this.O3 = false;
        this.P3 = null;
        this.Q3 = null;
        y56 y56Var = this.v4;
        if (y56Var != null) {
            this.v4 = null;
            y56Var.v();
        }
        t1a t1aVar = this.u4;
        if (t1aVar != null) {
            LinkedHashSet linkedHashSet = t1aVar.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                t1aVar.w.invalidate();
                t1aVar.v();
            }
            this.u4 = null;
        }
        this.x4 = -1;
        this.w4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean P3() {
        hs hsVar = ep7.s1(this.r3).q4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += U3((mm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList c3 = c3();
        yw9 yw9Var = new yw9();
        yw9Var.d = i2;
        yw9Var.b = c3.size() + yw9Var.b;
        for (int i3 = 0; i3 < c3.size(); i3++) {
            yw9.b((TL_iv.PageBlock) c3.get(i3), 1, yw9Var);
        }
        return yw9Var.a <= hsVar.j0.f() && yw9Var.b <= hsVar.k0.f() && yw9Var.c <= hsVar.l0.f() && yw9Var.d <= hsVar.m0.f() && yw9Var.e <= hsVar.n0.f();
    }

    public final g2a P4() {
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w()) {
            return null;
        }
        int i = xx9Var.p0;
        int i2 = xx9Var.s0;
        mm0 H4 = H4(i);
        if (i == i2 && H4 != null && D3(H4.b)) {
            return x2(i);
        }
        return null;
    }

    @Override // qsc
    public final void Q1(co9 co9Var) {
        int b;
        zqc G;
        mm0 mm0Var = null;
        if (co9Var != null && (b = co9Var.b()) >= 0 && (G = this.k3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mm0) {
                mm0Var = (mm0) obj;
            }
        }
        this.e4 = mm0Var;
        this.f4 = false;
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.r();
        }
    }

    public final Editable Q4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (A3(H4(i))) {
            yv9 L2 = L2(i);
            if (L2 != null) {
                return L2.getText();
            }
            return null;
        }
        if (J3()) {
            yv9 r4 = r4(i);
            if (r4 != null) {
                return r4.getText();
            }
            return null;
        }
        mm0 H4 = H4(i);
        if (H4 == null || !D3(H4.b)) {
            return null;
        }
        int k2 = k2(i);
        if (le9.x(i2, i4, k2, 0) >= le9.h(i2, i4, k2, 0)) {
            return null;
        }
        g2a x2 = x2(i);
        return x2 != null ? x2.getEditText().getText() : g2a.z(H4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock R4(mm0 mm0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!D3(mm0Var.b)) {
            return null;
        }
        Editable W4 = W4(mm0Var);
        int length = W4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = mm0Var.b;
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
                pj4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        g2a.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final yv9 S2() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return (yv9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                return ((g2a) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] S3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.Z3.size();
            ArrayList arrayList = this.Z3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, g2a.y(((mm0) this.Z3.get(size2)).b).length()};
            }
            int length = g2a.y(((mm0) arrayList.get(i2)).b).length();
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
        mm0 mm0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        xw9 xw9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        xw9 xw9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.x3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        mm0 mm0Var2 = (mm0) arrayList3.get(i5);
                        if (!mm0Var2.i && !A3(mm0Var2) && !H3(mm0Var2.b) && !o3(mm0Var2.b) && !(mm0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    mm0Var = (mm0) arrayList3.get(i);
                    mm0 mm0Var3 = (mm0) arrayList3.get(i2);
                    z = g2a.z(mm0Var.b);
                    z2 = i != i2 ? z : g2a.z(mm0Var3.b);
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
                    xw9Var = this.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !I3((mm0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock W3 = W3(mm0Var.b);
                            g2a.b(W3, subSequence);
                            arrayList2.add(0, new mm0(W3, mm0Var.c, mm0Var.d));
                        }
                        mm0Var = (mm0) y40.g(1, arrayList);
                        if (mm0Var != null) {
                            boolean A3 = A3(mm0Var);
                            TL_iv.PageBlock pageBlock = mm0Var.b;
                            if (A3) {
                                i6 = i2a.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || F3(pageBlock)) && (z3 = g2a.z(mm0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock W32 = W3(mm0Var3.b);
                                g2a.b(W32, subSequence2);
                                arrayList2.add(new mm0(W32, mm0Var3.c, mm0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (mm0) arrayList2.get(i7));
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
                        CharSequence z4 = g2a.z(((mm0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        g2a.b(mm0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    A4();
                    this.z3.e(false);
                    this.k3.O(false);
                    xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                    post(new gx9(this, mm0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                mm0Var = (mm0) arrayList3.get(i);
                mm0 mm0Var32 = (mm0) arrayList3.get(i2);
                z = g2a.z(mm0Var.b);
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
                xw9Var = this.V3;
                if (xw9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                mm0Var = (mm0) y40.g(1, arrayList);
                if (mm0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                A4();
                this.z3.e(false);
                this.k3.O(false);
                xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                }
                post(new gx9(this, mm0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean T1(mm0 mm0Var, mm0 mm0Var2, int i) {
        if (D3(mm0Var.b)) {
            TL_iv.PageBlock pageBlock = mm0Var2.b;
            ArrayList arrayList = mm0Var2.k;
            if (D3(pageBlock)) {
                View J1 = J1(mm0Var2);
                if (J1 instanceof g2a) {
                    yv9 editText = ((g2a) J1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = m14.n(g2a.z(mm0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, F3(mm0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        g2a.b(mm0Var.b, editText.getText());
                        mm0Var2.b = mm0Var.b;
                        mm0Var2.c = mm0Var.c;
                        mm0Var2.d = mm0Var.d;
                        mm0Var2.e = mm0Var.e;
                        mm0Var2.f = mm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mm0Var.k);
                        this.x3.remove(i - 1);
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

    public final mm0 T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                if (g2aVar.getEditText().isFocused() || (g2aVar.l() && g2aVar.h.isFocused())) {
                    return g2aVar.getRow();
                }
            }
        }
        return null;
    }

    public final int T3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            mm0 mm0Var = (mm0) arrayList.get(i3);
            if (A3(mm0Var)) {
                i2++;
            } else if (mm0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void T4(View view) {
        co9 W;
        int b;
        if (view == null || this.l3 == null || !this.o3 || (W = W(view)) == null || (b = W.b()) < 0 || this.k3.H(b) < 0) {
            return;
        }
        this.M3 = true;
        xx9 xx9Var = this.z3;
        if (xx9Var.w()) {
            xx9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.l3.s(W);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U1(TL_iv.PageBlock pageBlock) {
        xw9 xw9Var;
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.d();
        }
        mm0 T2 = T2();
        if (T2 == null) {
            T2 = this.o4;
        }
        ArrayList arrayList = this.x3;
        int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
        if (indexOf >= 0 && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = hv9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) T2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.y3.put(Long.valueOf(a), richText);
            }
            T2.k.add(Long.valueOf(a));
            T2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !T2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = T2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && T2.g == null && g2a.y(pageBlock2).isEmpty()) {
                T2.b = pageBlock;
                this.o4 = T2;
                if (o3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(T2) + 1;
                    if (indexOf2 >= arrayList.size() || H3(((mm0) arrayList.get(indexOf2)).b)) {
                        mm0 mm0Var = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            mm0Var.k.addAll(T2.k);
                        }
                        arrayList.add(indexOf2, mm0Var);
                        T2 = mm0Var;
                    } else {
                        T2 = (mm0) arrayList.get(indexOf2);
                    }
                }
                this.k3.O(false);
                xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.h();
                }
                post(new ex9(this, T2, b));
            }
        }
        mm0 mm0Var2 = new mm0(pageBlock, 0, 0);
        if (z) {
            mm0Var2.k.addAll(T2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, mm0Var2);
        } else {
            arrayList.add(mm0Var2);
        }
        T2 = mm0Var2;
        this.o4 = T2;
        if (o3(pageBlock)) {
        }
        this.k3.O(false);
        xw9Var = this.V3;
        if (xw9Var != null) {
        }
        post(new ex9(this, T2, b));
    }

    public final t1a U2() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return X2((yv9) findFocus);
        }
        return null;
    }

    public final void U4(mm0 mm0Var, nc7 nc7Var, p07 p07Var) {
        nz9 nz9Var = (nz9) this.l4.remove(nc7Var);
        if (nz9Var != null) {
            nz9Var.b();
        }
        IdentityHashMap identityHashMap = this.m4;
        jz9 jz9Var = (jz9) identityHashMap.remove(nc7Var);
        if (jz9Var != null) {
            jz9Var.a();
        }
        nc7Var.a = (byte) 1;
        nc7Var.f = 0.0f;
        jz9 jz9Var2 = new jz9(this.r3, p07Var, new e29((Object) this, (Object) nc7Var, (Object) mm0Var, (byte) 5));
        identityHashMap.put(nc7Var, jz9Var2);
        if (jz9Var2.f || jz9Var2.h || jz9Var2.n) {
            return;
        }
        jz9Var2.f = true;
        int i = p07Var.F;
        int i2 = p07Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(p07Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        byc bycVar = null;
        r8 = null;
        ArrayList arrayList = null;
        bycVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = p07Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            byc bycVar2 = new byc();
            bycVar2.a = 0L;
            bycVar2.d = 0.0f;
            long j = 3000;
            bycVar2.b = Math.min(3000L, p07Var.t);
            while (true) {
                long j2 = bycVar2.b;
                if (j2 <= 0) {
                    bycVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    bycVar2.b = j2 << 1;
                }
            }
            bycVar2.e = j;
            bycVar2.f = 1;
            bycVar2.g = 0;
            bycVar2.o = p07Var.I;
            bycVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            bycVar2.r = j;
            bycVar2.n = 30;
            bycVar2.w = j;
            bycVar2.B = p07Var.o;
            String str = p07Var.k;
            if (str != null) {
                bycVar2.C = str;
                ArrayList arrayList2 = p07Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = p07Var.q;
                }
                bycVar2.H = arrayList;
            } else {
                bycVar2.C = p07Var.j;
                bycVar2.H = p07Var.p;
            }
            bycVar2.J = true;
            h07 h07Var = p07Var.A;
            if (h07Var != null) {
                int i5 = h07Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * h07Var.e);
                i2 = (int) (i2 * h07Var.f);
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
                i7 = le9.f(i7, 16.0f, 1) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = le9.f(i8, 16.0f, 1) << 4;
            }
            bycVar2.k = i7;
            bycVar2.h = i7;
            bycVar2.l = i8;
            bycVar2.i = i8;
            bycVar2.m = -1;
            bycVar2.u = true;
            bycVar2.c = 0L;
            bycVar = bycVar2;
        }
        jz9Var2.d = bycVar;
        if (bycVar == null || !bycVar.b()) {
            jz9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(kj4.A(4), "rich_anim_" + hwa.p() + ".mp4").getAbsolutePath();
        jz9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        ug7 ug7Var = new ug7(jz9Var2.a, tL_message, null, false, false);
        jz9Var2.c = ug7Var;
        ug7Var.r0 = jz9Var2.d;
        v18 f3 = v18.f(jz9Var2.a);
        f3.a(jz9Var2, v18.c2);
        f3.a(jz9Var2, v18.d2);
        f3.a(jz9Var2, v18.e2);
        MediaController.x().e0(jz9Var2.c, false, false, false);
    }

    public final TLRPC.Document V2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.x3.size(); i2++) {
            for (nc7 nc7Var : U3((mm0) this.x3.get(i2))) {
                if (nc7Var != null && (document2 = nc7Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.w3;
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
        HashMap hashMap = iz9.a;
        synchronized (iz9.class) {
            document = j != 0 ? (TLRPC.Document) iz9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void V4(mm0 mm0Var, nc7 nc7Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.l4;
        nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var);
        if (nz9Var != null) {
            nz9Var.b();
        }
        nz9 nz9Var2 = new nz9(this.r3, str, z, i, i2, i3, new wx9(this, nc7Var, mm0Var));
        identityHashMap.put(nc7Var, nz9Var2);
        nz9Var2.d();
    }

    public final void W1(mm0 mm0Var, p07 p07Var) {
        ky9 ky9Var;
        if (mm0Var == null || !G3(mm0Var.b)) {
            return;
        }
        String str = p07Var.h;
        if (str == null) {
            str = p07Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        nc7 X3 = X3(p07Var, str2);
        boolean c = jz9.c(p07Var);
        TL_iv.PageBlock pageblockvideo = (p07Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (E3(mm0Var.b)) {
            j3(mm0Var.b).add(pageblockvideo);
            ArrayList arrayList = mm0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                mm0Var.h = arrayList;
            }
            arrayList.add(X3);
        } else {
            nc7 nc7Var = mm0Var.g;
            if (nc7Var == null || nc7Var.a == 0) {
                mm0Var.b = pageblockvideo;
                mm0Var.g = X3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = mm0Var.b.caption;
                dv9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(mm0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                mm0Var.h = arrayList3;
                arrayList3.add(mm0Var.g);
                mm0Var.h.add(X3);
                mm0Var.g = null;
                mm0Var.b = pageblockcollage;
            }
        }
        this.k3.O(false);
        v4(mm0Var);
        if (c) {
            U4(mm0Var, X3, p07Var);
            ky9Var = this;
        } else {
            ky9Var = this;
            ky9Var.V4(mm0Var, X3, str2, p07Var.b, p07Var.F, p07Var.G, p07Var.E);
        }
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        ky9Var.t3.onContentChanged();
    }

    public final int W2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (!mm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mm0 mm0Var2 = (mm0) arrayList.get(i5);
                    if (A3(mm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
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

    public final Editable W4(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        return J1 instanceof g2a ? ((g2a) J1).getEditText().getText() : g2a.z(mm0Var.b);
    }

    public final void X1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        TL_iv.RichMessage richMessage2 = this.w3;
        if (richMessage2 == null) {
            this.w3 = richMessage;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null) {
                richMessage2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null) {
                this.w3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Z2(arrayList4, richMessage.blocks, this.y3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            D4((mm0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.x3;
        int size = arrayList5.size();
        mm0 T2 = T2();
        if (T2 != null && (indexOf = arrayList5.indexOf(T2)) >= 0) {
            TL_iv.PageBlock pageBlock = T2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && g2a.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        Z3();
        A4();
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.onContentChanged();
        }
    }

    public final yv9 X4(int i, int i2) {
        View J4 = J4(i);
        if (J4 instanceof t1a) {
            return ((t1a) J4).m(i2);
        }
        return null;
    }

    public final mm0 Y1(mm0 mm0Var, int i) {
        int i2;
        ArrayList arrayList = this.B4;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        mm0 mm0Var2 = (mm0) arrayList.get(i2);
        if (mm0Var2.t != 0) {
            return mm0Var2;
        }
        return null;
    }

    public final void Y2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                g2aVar.f.L();
                g2aVar.h.L();
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).getEditText().L();
            }
        }
    }

    public final mm0 Y3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.B4;
            if (i >= arrayList.size()) {
                return null;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (!mm0Var.i) {
                if (mm0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    if (H3(pageBlock) && !o3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return mm0Var;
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
        ksc kscVar;
        String str;
        t1a t1aVar;
        k1c model;
        int max;
        int length;
        int length2;
        boolean z;
        int i5;
        ?? r6;
        int length3;
        xw9 xw9Var;
        int i6 = i2;
        int i7 = i4;
        mm0 H4 = H4(i);
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        mm0 mm0Var = (mm0) arrayList.get(indexOf);
        mm0 mm0Var2 = (mm0) arrayList.get(indexOf2);
        xx9 xx9Var = this.z3;
        int i8 = 1;
        if (indexOf == indexOf2 && A3(mm0Var)) {
            View J1 = J1(mm0Var);
            if (!(J1 instanceof lv9) || !(mm0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            yv9 editText = ((lv9) J1).getEditText();
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.d();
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
            int x = le9.x(i6, i7, length4, 0);
            spannableStringBuilder.replace(x, le9.h(i6, i7, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) mm0Var.b).title = i2a.f(spannableStringBuilder);
            int length5 = sb2.length() + x;
            xx9Var.e(false);
            xw9 xw9Var3 = this.V3;
            if (xw9Var3 != null) {
                xw9Var3.h();
            }
            post(new lx9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            kscVar = this.k3;
            str = "";
            if (i10 > indexOf2) {
                int i11 = i8;
                xw9 xw9Var4 = this.V3;
                if (xw9Var4 != null) {
                    xw9Var4.d();
                }
                TL_iv.PageBlock pageBlock = mm0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z3 = mm0Var2.b instanceof TL_iv.pageBlockTable;
                iy9 iy9Var = this.t3;
                if (z2) {
                    if (z3 && indexOf == indexOf2) {
                        int i12 = xx9Var.q0;
                        int i13 = xx9Var.t0;
                        View J12 = J1(mm0Var);
                        if ((J12 instanceof t1a) && (model = (t1aVar = (t1a) J12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i12 == 0 && i13 == 0) {
                                TL_iv.PageBlock pageBlock2 = mm0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    xw9 xw9Var5 = this.V3;
                                    if (xw9Var5 != null) {
                                        xw9Var5.d();
                                    }
                                    String l = i2a.l(pageblocktable.title);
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
                                    yv9 titleEditText = t1aVar.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    xx9Var.e(false);
                                    xw9 xw9Var6 = this.V3;
                                    if (xw9Var6 != null) {
                                        xw9Var6.h();
                                    }
                                    iy9Var.onContentChanged();
                                    post(new lx9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i15 = i12 - 1;
                                int i16 = i13 - 1;
                                int size = arrayList2.size();
                                if (i15 >= 0 && i15 < size && i16 >= 0 && i16 < size) {
                                    xw9 xw9Var7 = this.V3;
                                    if (xw9Var7 != null) {
                                        xw9Var7.d();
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
                                        String g = k1c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g.length()));
                                        String str3 = g.substring(0, max) + sb6 + g.substring(Math.max(0, Math.min(i7, g.length())));
                                        k1c.c(pagetablecell, str3);
                                        w1a m = t1aVar.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g2 = k1c.g(pagetablecell);
                                        max = Math.max(0, Math.min(i6, g2.length()));
                                        String concat = g2.substring(0, max).concat(sb6);
                                        k1c.c(pagetablecell, concat);
                                        w1a m2 = t1aVar.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i18 = i15 + 1; i18 < i16; i18++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i18);
                                            k1c.c(pagetablecell3, "");
                                            w1a m3 = t1aVar.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g3 = k1c.g(pagetablecell2);
                                        String substring = g3.substring(Math.max(0, Math.min(i7, g3.length())));
                                        k1c.c(pagetablecell2, substring);
                                        w1a m4 = t1aVar.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i19 = length + max;
                                    xx9Var.e(false);
                                    xw9 xw9Var8 = this.V3;
                                    if (xw9Var8 != null) {
                                        xw9Var8.h();
                                    }
                                    post(new e59((Object) t1aVar, (Object) pagetablecell, i19, (byte) 7));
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
                    boolean o32 = o3(mm0Var2.b);
                    if (o3) {
                        if (o32 && indexOf == indexOf2) {
                            View J13 = J1(mm0Var);
                            if (J13 instanceof ev9) {
                                ev9 ev9Var = (ev9) J13;
                                yv9 captionEditText = ev9Var.getCaptionEditText();
                                xw9 xw9Var9 = this.V3;
                                if (xw9Var9 != null) {
                                    xw9Var9.d();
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
                                int x2 = le9.x(i6, i7, length7, 0);
                                spannableStringBuilder2.replace(x2, le9.h(i6, i7, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                ev9Var.b();
                                int length8 = sb8.length() + x2;
                                xx9Var.e(false);
                                xw9 xw9Var10 = this.V3;
                                if (xw9Var10 != null) {
                                    xw9Var10.h();
                                }
                                post(new lx9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!o32) {
                        if (indexOf == indexOf2 && g2a.n(mm0Var.b) && xx9Var.q0 == i11 && xx9Var.t0 == i11) {
                            View J14 = J1(mm0Var);
                            if (J14 instanceof g2a) {
                                g2a g2aVar = (g2a) J14;
                                yv9 authorEditText = g2aVar.getAuthorEditText();
                                xw9 xw9Var11 = this.V3;
                                if (xw9Var11 != null) {
                                    xw9Var11.d();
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
                                int x3 = le9.x(i6, i7, length9, 0);
                                spannableStringBuilder3.replace(x3, le9.h(i6, i7, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                g2aVar.v();
                                int length10 = sb10.length() + x3;
                                xx9Var.e(false);
                                xw9 xw9Var12 = this.V3;
                                if (xw9Var12 != null) {
                                    xw9Var12.h();
                                }
                                iy9Var.onContentChanged();
                                post(new lx9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z4 = g2a.z(mm0Var.b);
                        CharSequence z5 = indexOf == indexOf2 ? z4 : g2a.z(mm0Var2.b);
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
                            g2a.b(mm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            g2a.b(mm0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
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
                                int i24 = mm0Var.c;
                                int i25 = mm0Var.d;
                                if (i25 > 0) {
                                    i25 += i22;
                                }
                                arrayList.add(i23, new mm0(pageblockparagraph, i24, i25));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            g2a.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i26 = mm0Var.c;
                            int i27 = mm0Var.d;
                            if (i27 > 0) {
                                i27 = (i27 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new mm0(pageblockparagraph2, i26, i27));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        A4();
                        mm0 mm0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (mm0) arrayList.get(indexOf);
                        byte b2 = 0;
                        xx9Var.e(false);
                        kscVar.O(false);
                        xw9 xw9Var13 = this.V3;
                        if (xw9Var13 != null) {
                            xw9Var13.h();
                        }
                        post(new gx9(this, mm0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            z = i8;
            if (((mm0) arrayList.get(i10)).i || A3((mm0) arrayList.get(i10))) {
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
        mm0 mm0Var4 = (mm0) arrayList.get(indexOf);
        mm0 mm0Var5 = (mm0) arrayList.get(indexOf2);
        boolean z6 = (i28 != indexOf || A3(mm0Var4) || mm0Var4.i) ? z ? 1 : 0 : false;
        boolean z7 = (i29 != indexOf2 || A3(mm0Var5) || mm0Var5.i) ? z ? 1 : 0 : false;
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
        xw9 xw9Var14 = this.V3;
        if (xw9Var14 != null) {
            xw9Var14.d();
        }
        if (!z8) {
            String y = g2a.y(mm0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i6, y.length())));
            if (!z9) {
                String y2 = g2a.y(mm0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i7, y2.length())));
            }
            g2a.c(mm0Var4.b, substring2 + sb12 + str);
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
                mm0Var4 = new mm0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i28, arrayList.size()), mm0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    mm0Var4 = new mm0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(mm0Var4);
                    length3 = r6;
                }
                A4();
                xx9Var.e(r6);
                kscVar.O(r6);
                xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.h();
                }
                post(new gx9(this, mm0Var4, length3, (byte) 3));
                return z;
            }
            String y3 = g2a.y(mm0Var5.b);
            g2a.c(mm0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i7, y3.length())))));
            arrayList.subList(i28, i29).clear();
            length3 = sb12.length();
            mm0Var4 = mm0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        A4();
        xx9Var.e(r6);
        kscVar.O(r6);
        xw9Var = this.V3;
        if (xw9Var != null) {
        }
        post(new gx9(this, mm0Var4, length3, (byte) 3));
        return z;
    }

    public final void Z3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                return;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (!mm0Var.k.isEmpty() && g2a.n(mm0Var.b)) {
                long a = hv9.a();
                TL_iv.RichText h = g2a.h(mm0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.y3.put(Long.valueOf(a), h);
                }
                mm0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = mm0Var.b.text;
                mm0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void a2() {
        g2a g2aVar;
        mm0 mm0Var;
        d2a d2aVar;
        this.k3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof g2a) && (mm0Var = (g2aVar = (g2a) childAt).y) != null && (d2aVar = g2aVar.H) != null) {
                g2aVar.d(mm0Var, d2aVar, g2aVar.I);
            }
        }
    }

    public final void a4(mm0 mm0Var) {
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf < 0) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        mm0Var2.k.addAll(mm0Var.k);
        arrayList.add(indexOf + 1, mm0Var2);
        A4();
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        post(new ex9(this, mm0Var2, (byte) 24));
    }

    public final void a5() {
        int[] K4 = K4();
        if (K4 != null) {
            int i = K4[0];
            int i2 = K4[1];
            if (i >= 0) {
                ArrayList arrayList = this.x3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                if (K3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        mm0 mm0Var = (mm0) arrayList.get(i3);
                        boolean z = mm0Var.i;
                        ArrayList arrayList2 = mm0Var.k;
                        if (!z && !A3(mm0Var)) {
                            if (g2a.n(mm0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = mm0Var.b.text;
                                mm0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                nk4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = hv9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        mm0 mm0Var2 = (mm0) arrayList.get(i4);
                        boolean z2 = mm0Var2.i;
                        ArrayList arrayList3 = mm0Var2.k;
                        if (!z2 && !A3(mm0Var2)) {
                            if (g2a.n(mm0Var2.b)) {
                                long a2 = hv9.a();
                                TL_iv.RichText h = g2a.h(mm0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.y3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = mm0Var2.b.text;
                                mm0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                A2();
                Z3();
                A4();
                xx9 xx9Var = this.z3;
                boolean z3 = xx9Var != null && xx9Var.w();
                mm0 mm0Var3 = (mm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                mm0 mm0Var4 = (mm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.k3.O(false);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                if (z3) {
                    post(new es9(this, mm0Var3, mm0Var4, (byte) 4));
                } else {
                    post(new ex9(this, mm0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean b2(int i, int i2) {
        xx9 xx9Var;
        ArrayList arrayList = this.Z3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] S3 = S3(max);
            int[] S32 = S3(max2);
            mm0 mm0Var = (mm0) this.Z3.get(S3[0]);
            if (S3[0] == S32[0] || max == max2) {
                View J1 = J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    yv9 editText = g2aVar.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(S3[1], length), Math.min(S32[1], length));
                }
            } else {
                View J12 = J1(mm0Var);
                View J13 = J1(this.Z3.get(S32[0]));
                if ((J12 instanceof g2a) && (J13 instanceof g2a)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.x3;
                        int size = arrayList2.size();
                        xx9Var = this.z3;
                        if (i3 >= size) {
                            break;
                        }
                        xx9Var.W(i3, g2a.y(((mm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    g2a g2aVar2 = (g2a) J12;
                    int length2 = g2aVar2.getEditText().length();
                    if (S3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!xx9Var.i0(g2aVar2, 0, S3[1], length2)) {
                        g2aVar2.A();
                        return true;
                    }
                    xx9Var.a0(0, S32[1], (g2a) J13);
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
        ky9 ky9Var;
        int i4;
        int i5;
        ky9 ky9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.x3;
            mm0 mm0Var = (mm0) arrayList2.get(i6);
            boolean z3 = mm0Var.i;
            ArrayList arrayList3 = mm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mm0 mm0Var2 = (mm0) arrayList2.get(i7);
                    if (mm0Var2.k.size() <= i3 || ((Long) mm0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> b3 = this.b3(i6, i7, i3 + 1, true);
                if (b3.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.y3.get(l);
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
            } else if (A3(mm0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mm0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int T3 = this.T3(i6);
                pageblockdetails.blocks = this.b3(i6 + 1, Math.min(T3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = T3 + 1;
            } else {
                int i8 = mm0Var.c;
                if (i8 <= 0) {
                    M2(mm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    ky9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        ky9Var = this;
                    } else {
                        z2 = false;
                        ky9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock m2 = ky9Var.m2(i6, i8, i4, i5, z2, iArr);
                    ky9Var2 = ky9Var;
                    if (m2 != null) {
                        arrayList.add(m2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = ky9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && C3((TL_iv.PageBlock) y40.g(1, arrayList))) {
                nk4.v(1, arrayList);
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
    public final boolean b4(mm0 mm0Var, boolean z) {
        int i;
        boolean z2;
        yv9 editText;
        Editable text;
        int i2;
        xw9 xw9Var;
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            ArrayList arrayList2 = mm0Var.k;
            byte b = 1;
            if (F3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                e5(mm0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = mm0Var.c;
            byte b2 = 2;
            int i4 = -1;
            ksc kscVar = this.k3;
            if (i3 > 0) {
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.d();
                }
                View J1 = J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    if (g2aVar.getEditText().isFocused()) {
                        i4 = g2aVar.getEditText().getSelectionEnd();
                    }
                }
                w2(indexOf);
                A4();
                if (!(findFocus() instanceof yv9)) {
                    kscVar.O(false);
                    xw9 xw9Var3 = this.V3;
                    if (xw9Var3 != null) {
                        xw9Var3.h();
                    }
                    post(new ox9(this, mm0Var, b));
                    return true;
                }
                a2();
                xw9 xw9Var4 = this.V3;
                if (xw9Var4 != null) {
                    xw9Var4.h();
                }
                if (i4 >= 0) {
                    post(new gx9(this, mm0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((mm0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            mm0 mm0Var2 = (mm0) arrayList.get(indexOf - 1);
                            if (mm0Var2.k.size() > size) {
                            }
                        }
                        xw9Var = this.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        A2();
                        A4();
                        if (findFocus() instanceof yv9) {
                            kscVar.O(false);
                            xw9 xw9Var5 = this.V3;
                            if (xw9Var5 != null) {
                                xw9Var5.h();
                            }
                            post(new ox9(this, mm0Var, b2));
                            return true;
                        }
                        j5();
                        xw9 xw9Var6 = this.V3;
                        if (xw9Var6 != null) {
                            xw9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((mm0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            mm0 mm0Var3 = (mm0) arrayList.get(i5);
                            if (mm0Var3.k.size() > size2) {
                            }
                        }
                    }
                    xw9Var = this.V3;
                    if (xw9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    A2();
                    A4();
                    if (findFocus() instanceof yv9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    mm0 mm0Var4 = (mm0) arrayList.get(i6);
                    if (mm0Var4.i && D3(mm0Var.b)) {
                        View J12 = J1(mm0Var);
                        if ((J12 instanceof g2a) && ((g2a) J12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                mm0 mm0Var5 = (mm0) arrayList.get(i8);
                                if (!mm0Var5.i) {
                                    if (A3(mm0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                xw9 xw9Var7 = this.V3;
                                if (xw9Var7 != null) {
                                    xw9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((mm0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, mm0Var);
                                mm0 mm0Var6 = (mm0) arrayList.get(indexOf - 2);
                                if (A3(mm0Var6) || mm0Var6.i || !T1(mm0Var6, mm0Var, i6)) {
                                    A4();
                                    j5();
                                }
                                xw9 xw9Var8 = this.V3;
                                if (xw9Var8 != null) {
                                    xw9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (A3(mm0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((mm0) arrayList.get(i2)).i && D3(mm0Var.b)) {
                        View J13 = J1(mm0Var);
                        if ((J13 instanceof g2a) && ((g2a) J13).getEditText().isFocused()) {
                            xw9 xw9Var9 = this.V3;
                            if (xw9Var9 != null) {
                                xw9Var9.d();
                            }
                            yv9 editText2 = ((g2a) J1(mm0Var)).getEditText();
                            CharSequence m = m14.m(i2a.r(((TL_iv.pageBlockDetails) mm0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.m2 = true;
                                text2.insert(0, m);
                                editText2.m2 = false;
                            }
                            g2a.b(mm0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            A4();
                            j5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            xw9 xw9Var10 = this.V3;
                            if (xw9Var10 != null) {
                                xw9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (A3(mm0Var4) || mm0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (A3(mm0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((mm0) arrayList.get(i)).i)) {
                            return true;
                        }
                        xw9 xw9Var11 = this.V3;
                        if (xw9Var11 != null) {
                            xw9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        A4();
                        kscVar.O(false);
                        xw9 xw9Var12 = this.V3;
                        if (xw9Var12 != null) {
                            xw9Var12.h();
                        }
                        post(new ox9(this, mm0Var4, (byte) 3));
                        return true;
                    }
                    boolean H3 = H3(mm0Var4.b);
                    xw9 xw9Var13 = this.V3;
                    byte b3 = 4;
                    if (H3) {
                        if (xw9Var13 != null) {
                            xw9Var13.d();
                        }
                        arrayList.remove(i6);
                        A4();
                        if (!(findFocus() instanceof yv9)) {
                            kscVar.O(false);
                            xw9 xw9Var14 = this.V3;
                            if (xw9Var14 != null) {
                                xw9Var14.h();
                            }
                            post(new ox9(this, mm0Var, b3));
                            return true;
                        }
                        j5();
                        xw9 xw9Var15 = this.V3;
                        if (xw9Var15 != null) {
                            xw9Var15.h();
                            return true;
                        }
                    } else {
                        if (xw9Var13 != null) {
                            xw9Var13.d();
                        }
                        if (!T1(mm0Var4, mm0Var, indexOf)) {
                            View J14 = J1(mm0Var4);
                            ArrayList arrayList5 = this.B4;
                            int indexOf2 = arrayList5.indexOf(mm0Var);
                            if (!(J14 instanceof g2a) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = g2a.z(mm0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) g2a.z(mm0Var.b));
                                g2a.b(mm0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                A2();
                                A4();
                                kscVar.O(false);
                                xw9 xw9Var16 = this.V3;
                                if (xw9Var16 != null) {
                                    xw9Var16.h();
                                }
                                post(new gx9(this, mm0Var4, length2, (byte) 5));
                                return true;
                            }
                            g2a g2aVar2 = (g2a) J14;
                            yv9 editText3 = g2aVar2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = g2a.z(mm0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.m2 = true;
                                text3.append((CharSequence) z4);
                                editText3.m2 = false;
                            }
                            g2a.b(mm0Var4.b, editText3.getText());
                            View J15 = J1(mm0Var);
                            if (!(J15 instanceof g2a) || (text = (editText = ((g2a) J15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.m2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.m2 = false;
                            }
                            g2aVar2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean A2 = A2();
                            A4();
                            if (A2) {
                                kscVar.O(false);
                                xw9 xw9Var17 = this.V3;
                                if (xw9Var17 != null) {
                                    xw9Var17.h();
                                }
                                post(new gx9(this, mm0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            kscVar.T();
                            x4(indexOf);
                            ln9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            kscVar.s(indexOf2);
                            if ((mm0Var4.d > 0 || mm0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                kscVar.m(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new fx9(this, itemAnimator, (byte) 2));
                            xw9 xw9Var18 = this.V3;
                            if (xw9Var18 == null) {
                                return z2;
                            }
                            xw9Var18.h();
                            return z2;
                        }
                        xw9 xw9Var19 = this.V3;
                        if (xw9Var19 != null) {
                            xw9Var19.h();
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
    public final void b5(mm0 mm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        mm0 mm0Var2;
        xw9 xw9Var;
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0) {
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.d();
            }
            mm0Var.b = pageBlock;
            mm0Var.c = i;
            mm0Var.d = i2;
            mm0Var.e = z;
            mm0Var.f = z2;
            A4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || H3(((mm0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new mm0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (H3(pageBlock)) {
                if (G3(pageBlock) && mm0Var.g == null) {
                    mm0Var.g = new nc7();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || H3(((mm0) arrayList.get(i4)).b)) {
                    mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, mm0Var2);
                } else {
                    mm0Var2 = (mm0) arrayList.get(i4);
                }
                if (mm0Var2 == mm0Var || z3 || H3(pageBlock) || !(findFocus() instanceof yv9)) {
                    this.k3.O(false);
                    xw9Var = this.V3;
                    if (xw9Var != null) {
                        xw9Var.h();
                    }
                    post(new ex9(this, mm0Var2, (byte) 17));
                }
                a2();
                xw9 xw9Var3 = this.V3;
                if (xw9Var3 != null) {
                    xw9Var3.h();
                }
                View J1 = J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(g2aVar.getEditText().length());
                    return;
                }
                return;
            }
            mm0Var2 = mm0Var;
            if (mm0Var2 == mm0Var) {
            }
            this.k3.O(false);
            xw9Var = this.V3;
            if (xw9Var != null) {
            }
            post(new ex9(this, mm0Var2, (byte) 17));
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
            ArrayList arrayList6 = this.x3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            mm0 mm0Var = (mm0) arrayList6.get(i6);
            ArrayList arrayList7 = mm0Var.j;
            ArrayList arrayList8 = mm0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (mm0Var.i) {
                if (!arrayList.isEmpty()) {
                    nk4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new hv9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((hv9) arrayList.get(i9));
                }
                int max = Math.max(i5, mm0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = mm0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(hv9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !H3(mm0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(mm0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new hv9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new hv9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (A3(mm0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) mm0Var.b).open;
                    hv9.a();
                    arrayList.add(new hv9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (g2a.n(mm0Var.b)) {
                    hv9.a();
                    arrayList7.add(new hv9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList c3() {
        return b3(0, this.x3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c4(mm0 mm0Var, boolean z) {
        int i;
        xw9 xw9Var;
        int indexOf = this.x3.indexOf(mm0Var);
        if (indexOf >= 0) {
            View J1 = J1(mm0Var);
            if (J1 instanceof g2a) {
                g2a g2aVar = (g2a) J1;
                if (g2aVar.getEditText().isFocused()) {
                    i = g2aVar.getEditText().getSelectionEnd();
                    xw9Var = this.V3;
                    if (xw9Var != null) {
                        xw9Var.d();
                    }
                    if (t3(indexOf, z, false)) {
                        A4();
                        if (findFocus() instanceof yv9) {
                            a2();
                        } else {
                            this.k3.O(false);
                        }
                        xw9 xw9Var2 = this.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new gx9(this, mm0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            xw9Var = this.V3;
            if (xw9Var != null) {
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
        t1a t1aVar;
        int[] l5;
        int[] l52;
        ArrayList arrayList;
        boolean z;
        int length;
        ev9 ev9Var;
        g2a g2aVar;
        int l;
        if (this.x3.isEmpty()) {
            return false;
        }
        xx9 xx9Var = this.z3;
        boolean w = xx9Var.w();
        SparseIntArray sparseIntArray = xx9Var.y0;
        stb stbVar = xx9Var.m0;
        j4c j4cVar = null;
        if (w) {
            int i = xx9Var.p0;
            if (i == xx9Var.s0) {
                View J4 = J4(i);
                if ((J4 instanceof t1a) && (((l5 = l5((t1aVar = (t1a) J4))) == null || xx9Var.q0 != 0 || xx9Var.r0 != 0 || xx9Var.t0 != l5[0] || xx9Var.u0 != l5[1]) && (l52 = l5(t1aVar)) != null)) {
                    int i2 = l52[0];
                    int i3 = l52[1];
                    ArrayList arrayList2 = xx9Var.A0;
                    int c0 = xx9Var.c0(t1aVar);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        xx9Var.W = t1aVar;
                        xx9Var.s0 = c0;
                        xx9Var.p0 = c0;
                        xx9Var.q0 = 0;
                        xx9Var.t0 = i2;
                        xx9Var.r0 = 0;
                        xx9Var.u0 = i3;
                        xx9Var.u = 0;
                        xx9Var.v = i3;
                        xx9Var.B0 = c0;
                        xx9Var.D0 = 0;
                        xx9Var.C0 = 0;
                        xx9Var.g0(t1aVar, c0);
                        arrayList2.clear();
                        t1aVar.j(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            xx9Var.a = ((u4c) arrayList2.get(0)).getX();
                            xx9Var.b = ((u4c) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            xx9Var.a = ((u4c) arrayList2.get(0)).getX();
                            xx9Var.b = ((u4c) arrayList2.get(0)).getY();
                        }
                        v4c v4cVar = xx9Var.C;
                        if (v4cVar != null) {
                            v4cVar.setVisibility(0);
                        }
                        xx9Var.S();
                        xx9Var.v();
                        xx9Var.t();
                        cm.r(stbVar);
                        cm.f3(stbVar);
                        anf anfVar = xx9Var.D;
                        if (anfVar != null) {
                            anfVar.a(true);
                        }
                        t1aVar.invalidate();
                        return true;
                    }
                }
            }
        } else {
            yv9 S2 = S2();
            if (S2 != 0 && S2.getText() != null && (length = S2.getText().length()) > 0) {
                t1a X2 = X2(S2);
                if (X2 != null) {
                    if (S2 == X2.getTitleEditText()) {
                        l = 0;
                    } else {
                        w1a q = X2.q(S2);
                        l = q != null ? X2.l(q.b) : -1;
                    }
                    if (l >= 0) {
                        S2.setSelection(S2.getSelectionEnd());
                        z = xx9Var.i0(X2, l, 0, length);
                    }
                } else {
                    if (!(S2 instanceof ev9)) {
                        ViewParent parent = S2.getParent();
                        while (true) {
                            if (parent == null) {
                                ev9Var = null;
                                break;
                            }
                            if (parent instanceof ev9) {
                                ev9Var = (ev9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        ev9Var = (ev9) S2;
                    }
                    if (ev9Var instanceof j4c) {
                        S2.setSelection(S2.getSelectionEnd());
                        z = xx9Var.i0((j4c) ev9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = S2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                g2aVar = null;
                                break;
                            }
                            if (parent2 instanceof g2a) {
                                g2aVar = (g2a) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (g2aVar != null) {
                            int i4 = S2 == g2aVar.getAuthorEditText() ? 1 : 0;
                            S2.setSelection(S2.getSelectionEnd());
                            z = xx9Var.i0(g2aVar, i4, 0, length);
                        }
                    }
                }
            }
            z = false;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.B4;
            if (i5 >= arrayList.size()) {
                break;
            }
            mm0 mm0Var = (mm0) arrayList.get(i5);
            long j = mm0Var.t;
            if (j != 0) {
                xx9Var.W(i5, i2a.l((TL_iv.RichText) this.y3.get(Long.valueOf(j))));
            } else {
                xx9Var.W(i5, g2a.y(mm0Var.b));
                if (g2a.n(mm0Var.b)) {
                    String l2 = i2a.l(g2a.h(mm0Var.b));
                    if (!l2.isEmpty()) {
                        xx9Var.w0.put(65536 + i5, k4c.X(l2));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        mm0 mm0Var2 = (mm0) arrayList.get(size);
        String l3 = (mm0Var2.t == 0 && g2a.n(mm0Var2.b)) ? i2a.l(g2a.h(mm0Var2.b)) : "";
        if (l3.isEmpty()) {
            xx9Var.h0(0, size);
            return true;
        }
        int length2 = l3.length();
        if (size >= 0) {
            if (xx9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= xx9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = xx9Var.F.getChildAt(i6);
                    if (childAt instanceof j4c) {
                        j4c j4cVar2 = (j4c) childAt;
                        if (xx9Var.c0(j4cVar2) == size) {
                            j4cVar = j4cVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            xx9Var.W = j4cVar;
            xx9Var.u = 0;
            xx9Var.v = length2;
            xx9Var.p0 = 0;
            xx9Var.s0 = size;
            xx9Var.q0 = 0;
            xx9Var.t0 = 1;
            xx9Var.r0 = 0;
            xx9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            xx9Var.B0 = 0;
            xx9Var.D0 = 0;
            xx9Var.C0 = 0;
            v4c v4cVar2 = xx9Var.C;
            if (v4cVar2 != null) {
                v4cVar2.setVisibility(0);
            }
            xx9Var.S();
            xx9Var.v();
            xx9Var.t();
            cm.r(stbVar);
            cm.f3(stbVar);
            anf anfVar2 = xx9Var.D;
            if (anfVar2 != null) {
                anfVar2.a(true);
            }
        }
        return true;
    }

    public final void d2(ug7 ug7Var) {
        TLRPC.Document F0;
        if (ug7Var == null || (F0 = ug7Var.F0()) == null) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        mm0 mm0Var = new mm0(pageblockaudio, 0, 0);
        nc7 nc7Var = new nc7();
        mm0Var.g = nc7Var;
        nc7Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = ug7Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            nc7 nc7Var2 = mm0Var.g;
            nc7Var2.i = F0;
            nc7Var2.e = str;
            nc7Var2.a = (byte) 1;
            nc7Var2.f = 0.0f;
        } else {
            nc7Var.h = F0;
            nc7Var.i = F0;
            nc7Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        x3(mm0Var);
        if (z) {
            nc7 nc7Var3 = mm0Var.g;
            String str2 = nc7Var3.e;
            IdentityHashMap identityHashMap = this.l4;
            nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var3);
            if (nz9Var != null) {
                nz9Var.b();
            }
            nz9 nz9Var2 = new nz9(this.r3, str2, F0, new vx9(this, nc7Var3, mm0Var));
            identityHashMap.put(nc7Var3, nz9Var2);
            nz9Var2.d();
        }
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        this.t3.onContentChanged();
    }

    public final boolean d3() {
        ArrayList arrayList = this.x3;
        mm0 mm0Var = arrayList.isEmpty() ? null : (mm0) y40.g(1, arrayList);
        if (mm0Var != null && !H3(mm0Var.b) && !mm0Var.i && !A3(mm0Var) && !N2(mm0Var.b)) {
            if (!(J1(mm0Var) instanceof g2a)) {
                return false;
            }
            h3(mm0Var);
            return true;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mm0Var2);
        this.k3.O(false);
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        post(new ex9(this, mm0Var2, (byte) 20));
        return true;
    }

    public final void d4() {
        if (this.U3) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.h();
        }
        this.t3.n();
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
        w1a m;
        int lineForVertical3;
        if (view != 0) {
            xx9 xx9Var = this.z3;
            if (!xx9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof g2a) {
                    g2a g2aVar = (g2a) view;
                    yv9 yv9Var = g2aVar.h;
                    yv9 yv9Var2 = g2aVar.f;
                    LinearLayout linearLayout = g2aVar.b;
                    if (g2a.x(yv9Var2, yv9Var2.getLeft() + linearLayout.getLeft(), yv9Var2.getTop() + linearLayout.getTop(), left, top) || (yv9Var.getVisibility() == 0 && g2a.x(yv9Var, yv9Var.getLeft(), yv9Var.getTop(), left, top))) {
                        xx9Var.j0(g2aVar, left, top);
                        xx9Var.k0();
                        return true;
                    }
                } else if (view instanceof t1a) {
                    t1a t1aVar = (t1a) view;
                    s1a s1aVar = t1aVar.x;
                    oy9 oy9Var = t1aVar.s;
                    v1a v1aVar = t1aVar.w;
                    TL_iv.pageTableCell o = t1aVar.o(left, top);
                    if (o != null && (m = v1aVar.m(o)) != null) {
                        yv9 yv9Var3 = m.a;
                        int scrollX = oy9Var.getScrollX() + (((left - oy9Var.getLeft()) - s1aVar.getLeft()) - v1aVar.getLeft());
                        int top2 = ((top - oy9Var.getTop()) - s1aVar.getTop()) - v1aVar.getTop();
                        int left2 = (scrollX - m.getLeft()) - yv9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - yv9Var3.getTop();
                        Layout layout = yv9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - yv9Var3.getPaddingTop();
                            int paddingLeft = left2 - yv9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    yv9 yv9Var4 = t1aVar.r;
                    Layout layout2 = yv9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (yv9Var4.getPaddingLeft() + yv9Var4.getLeft());
                        int paddingTop2 = top - (yv9Var4.getPaddingTop() + yv9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof ev9) {
                    if (((ev9) view).a(left, top)) {
                        xx9Var.j0(view, left, top);
                        xx9Var.k0();
                        return true;
                    }
                } else if (view instanceof lv9) {
                    lv9 lv9Var = (lv9) view;
                    yv9 yv9Var5 = lv9Var.d;
                    Layout layout3 = yv9Var5.getLayout();
                    if (layout3 != null && yv9Var5.length() != 0) {
                        int paddingLeft3 = left - (yv9Var5.getPaddingLeft() + yv9Var5.getLeft());
                        int paddingTop3 = top - (yv9Var5.getPaddingTop() + yv9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = cm.M(24.0f);
                            int max = Math.max(0, (yv9Var5.getWidth() - yv9Var5.getPaddingLeft()) - yv9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                xx9Var.j0(lv9Var, left, top);
                                xx9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof dz9) {
                    dz9 dz9Var = (dz9) view;
                    if (dz9Var.x != null) {
                        int[] iArr = new int[4];
                        dz9Var.h(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            xx9Var.j0(view, left, top);
                            xx9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // qsc, bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mm0 mm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mm0 mm0Var2;
        mm0 mm0Var3;
        float f;
        mm0 mm0Var4;
        boolean z;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.B4;
                if (i4 >= childCount) {
                    break;
                }
                int U = RecyclerView.U(getChildAt(i4));
                mm0 mm0Var5 = (U < 0 || U >= arrayList.size()) ? null : (mm0) arrayList.get(U);
                if (mm0Var5 != null) {
                    ArrayList arrayList3 = mm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.C4 == null) {
                    ar9 ar9Var = new ar9(this);
                    this.C4 = ar9Var;
                    ar9Var.a(null, null, null, this.s3, 1);
                    xjf.a(this.C4, this.s3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mm0 mm0Var6 = null;
                    mm0 mm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            mm0Var = (U2 < 0 || U2 >= arrayList.size()) ? null : (mm0) arrayList.get(U2);
                            if (mm0Var != null) {
                                ArrayList arrayList4 = mm0Var.k;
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
                            mm0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mm0Var2 = mm0Var6;
                            mm0Var3 = mm0Var7;
                            f = f3;
                        } else {
                            int s4 = s4(i6, mm0Var6, true);
                            l2 = l;
                            int s42 = s4(i6, mm0Var7, false);
                            if (f4 - f2 <= cm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = cm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = cm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int y = ny6.y(16.0f, getWidth(), M);
                                if (y - M2 > cm.M(8.0f)) {
                                    float floor = (float) Math.floor(hwa.U0 / 3.0f);
                                    RectF rectF = cm.P;
                                    rectF.set(M2, s4 + f2, y, f4 - s42);
                                    mm0Var2 = mm0Var6;
                                    mm0Var3 = mm0Var7;
                                    this.C4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.C4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mm0Var2 = mm0Var6;
                            mm0Var3 = mm0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            mm0Var7 = mm0Var3;
                            f3 = f;
                            mm0Var4 = mm0Var2;
                        } else {
                            if (z2) {
                                mm0Var4 = mm0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mm0Var4 = mm0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (mm0Var == null || mm0Var != this.e4) {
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
                            mm0Var7 = mm0Var;
                        }
                        i7++;
                        mm0Var6 = mm0Var4;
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

    public final void e3(mm0 mm0Var, boolean z) {
        View J1 = J1(mm0Var);
        if (!(J1 instanceof l1a)) {
            f3(mm0Var, z);
            return;
        }
        yv9 yv9Var = ((l1a) J1).r;
        yv9Var.P();
        yv9Var.setSelection(z ? yv9Var.length() : 0);
    }

    public final void e4() {
        int length;
        int x;
        int h;
        int length2;
        int x2;
        int h2;
        int length3;
        int x3;
        int h3;
        int length4;
        int x4;
        int h4;
        yv9 X4;
        int length5;
        int x5;
        int h5;
        boolean O3 = O3();
        xx9 xx9Var = this.z3;
        if (O3) {
            int i = xx9Var.p0;
            int i2 = xx9Var.q0;
            if (i2 != xx9Var.t0 || (X4 = X4(i, i2)) == null || (x5 = le9.x(xx9Var.r0, xx9Var.u0, (length5 = X4.length()), 0)) >= (h5 = le9.h(xx9Var.r0, xx9Var.u0, length5, 0))) {
                return;
            }
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            if (i2a.h(X4.getText(), x5, h5)) {
                i2a.n(X4.getText(), x5, h5);
                X4.f();
                n4(i, i2);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                w4();
            }
            X4.Y1 = x5;
            X4.Z1 = h5;
            X4.D();
            return;
        }
        if (B3()) {
            int i3 = xx9Var.p0;
            yv9 L2 = L2(i3);
            if (L2 == null || (x4 = le9.x(xx9Var.r0, xx9Var.u0, (length4 = L2.length()), 0)) >= (h4 = le9.h(xx9Var.r0, xx9Var.u0, length4, 0))) {
                return;
            }
            xw9 xw9Var3 = this.V3;
            if (xw9Var3 != null) {
                xw9Var3.d();
            }
            if (i2a.h(L2.getText(), x4, h4)) {
                i2a.n(L2.getText(), x4, h4);
                L2.f();
                l4(i3);
                xw9 xw9Var4 = this.V3;
                if (xw9Var4 != null) {
                    xw9Var4.h();
                }
                w4();
            }
            L2.Y1 = x4;
            L2.Z1 = h4;
            L2.D();
            return;
        }
        if (z3()) {
            int i4 = xx9Var.p0;
            yv9 v2 = v2(i4);
            if (v2 == null || (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = v2.length()), 0)) >= (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                return;
            }
            xw9 xw9Var5 = this.V3;
            if (xw9Var5 != null) {
                xw9Var5.d();
            }
            if (i2a.h(v2.getText(), x3, h3)) {
                i2a.n(v2.getText(), x3, h3);
                v2.f();
                k4(i4);
                xw9 xw9Var6 = this.V3;
                if (xw9Var6 != null) {
                    xw9Var6.h();
                }
                w4();
            }
            v2.Y1 = x3;
            v2.Z1 = h3;
            v2.D();
            return;
        }
        if (J3()) {
            int i5 = xx9Var.p0;
            yv9 r4 = r4(i5);
            if (r4 == null || (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = r4.length()), 0)) >= (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                return;
            }
            xw9 xw9Var7 = this.V3;
            if (xw9Var7 != null) {
                xw9Var7.d();
            }
            if (i2a.h(r4.getText(), x2, h2)) {
                i2a.n(r4.getText(), x2, h2);
                r4.f();
                m4(i5);
                xw9 xw9Var8 = this.V3;
                if (xw9Var8 != null) {
                    xw9Var8.h();
                }
                w4();
            }
            r4.Y1 = x2;
            r4.Z1 = h2;
            r4.D();
            return;
        }
        g2a P4 = P4();
        if (P4 == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = P4.getEditText().length()), 0)) >= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
            return;
        }
        xw9 xw9Var9 = this.V3;
        if (xw9Var9 != null) {
            xw9Var9.d();
        }
        if (i2a.h(P4.getEditText().getText(), x, h)) {
            i2a.n(P4.getEditText().getText(), x, h);
            P4.getEditText().f();
            P4.w();
            xw9 xw9Var10 = this.V3;
            if (xw9Var10 != null) {
                xw9Var10.h();
            }
            w4();
        }
        yv9 editText = P4.getEditText();
        editText.Y1 = x;
        editText.Z1 = h;
        P4.getEditText().D();
    }

    public final void e5(mm0 mm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.x3;
        if (arrayList.indexOf(mm0Var2) < 0 || A3(mm0Var2) || mm0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = mm0Var2.b;
        if (pageBlock != pageBlock2 && D3(pageBlock2) && D3(pageBlock)) {
            g2a x2 = x2(arrayList.indexOf(mm0Var2));
            g2a.b(pageBlock, x2 != null ? x2.getEditText().getText() : g2a.z(mm0Var2.b));
            TL_iv.RichText h = g2a.h(mm0Var2.b);
            if (h != null && g2a.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        b5(mm0Var2, pageBlock, i, i2, z, z2);
    }

    public final void f2(TLRPC.Document document, String str) {
        if (document != null) {
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            mm0 mm0Var = new mm0(pageblockdocument, 0, 0);
            nc7 nc7Var = new nc7();
            mm0Var.g = nc7Var;
            nc7Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                nc7Var.h = document;
                nc7Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !fr1.t(str)) {
                    return;
                }
                nc7 nc7Var2 = mm0Var.g;
                nc7Var2.h = document;
                nc7Var2.e = str;
                nc7Var2.a = (byte) 1;
                nc7Var2.f = 0.0f;
            }
            x3(mm0Var);
            if (z) {
                nc7 nc7Var3 = mm0Var.g;
                IdentityHashMap identityHashMap = this.l4;
                nz9 nz9Var = (nz9) identityHashMap.remove(nc7Var3);
                if (nz9Var != null) {
                    nz9Var.b();
                }
                nz9 nz9Var2 = new nz9(this.r3, str, document, new ux9(this, nc7Var3, mm0Var, str));
                identityHashMap.put(nc7Var3, nz9Var2);
                nz9Var2.d();
            }
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            this.t3.onContentChanged();
        }
    }

    public final void f3(mm0 mm0Var, boolean z) {
        View J1 = J1(mm0Var);
        if (!(J1 instanceof t1a)) {
            if (z && (J1 instanceof g2a)) {
                g2a g2aVar = (g2a) J1;
                if (g2aVar.l()) {
                    g2aVar.f();
                    return;
                }
            }
            yv9 V3 = V3(J1);
            if (V3 == null) {
                g3(mm0Var);
                return;
            }
            V3.P();
            if (z) {
                V3.setSelection(V3.length());
                return;
            }
            return;
        }
        t1a t1aVar = (t1a) J1;
        yv9 yv9Var = t1aVar.r;
        k1c k1cVar = t1aVar.J;
        if (k1cVar != null) {
            if (!z) {
                yv9Var.P();
                yv9Var.setSelection(0);
            } else {
                if (k1cVar.g.isEmpty()) {
                    return;
                }
                w1a m = t1aVar.w.m((TL_iv.pageTableCell) y40.g(1, t1aVar.J.g));
                if (m != null) {
                    yv9 yv9Var2 = m.a;
                    yv9Var2.P();
                    yv9Var2.setSelection(yv9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f4(int i) {
        xw9 xw9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int x;
        int h;
        int length2;
        int x2;
        int h2;
        int length3;
        int x3;
        int h3;
        xw9 xw9Var2;
        int i4;
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w()) {
            return;
        }
        boolean O3 = O3();
        iy9 iy9Var = this.t3;
        int i5 = 0;
        if (O3) {
            int i6 = xx9Var.p0;
            int i7 = xx9Var.q0;
            int i8 = xx9Var.t0;
            int i9 = xx9Var.r0;
            int i10 = xx9Var.u0;
            boolean N3 = N3(i, i6, i7, i9, i8, i10);
            int z2 = !N3 ? z2(i) : 0;
            xw9 xw9Var3 = this.V3;
            if (xw9Var3 != null) {
                xw9Var3.d();
            }
            this.U3 = true;
            int i11 = i7;
            boolean z3 = false;
            while (i11 <= i8) {
                yv9 X4 = X4(i6, i11);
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
            this.U3 = false;
            if (z3 && (xw9Var2 = this.V3) != null) {
                xw9Var2.h();
            }
            iy9Var.n();
            if (z3) {
                w4();
                return;
            }
            return;
        }
        if (B3()) {
            int i15 = xx9Var.p0;
            yv9 L2 = L2(i15);
            if (L2 == null || (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = L2.length()), 0)) >= (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                return;
            }
            boolean z4 = (L2.c(x3, h3) & i) == 0;
            xw9 xw9Var4 = this.V3;
            if (xw9Var4 != null) {
                xw9Var4.d();
            }
            this.U3 = true;
            if (z4) {
                int z22 = z2(i);
                if (z22 != 0) {
                    L2.b(z22, x3, h3);
                }
                L2.a(i, x3, h3);
            } else {
                L2.b(i, x3, h3);
            }
            this.U3 = false;
            l4(i15);
            L2.f();
            L2.requestLayout();
            xw9 xw9Var5 = this.V3;
            if (xw9Var5 != null) {
                xw9Var5.h();
            }
            iy9Var.n();
            w4();
            return;
        }
        if (z3()) {
            int i16 = xx9Var.p0;
            yv9 v2 = v2(i16);
            if (v2 == null || (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = v2.length()), 0)) >= (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                return;
            }
            boolean z5 = (v2.c(x2, h2) & i) == 0;
            int z23 = z5 ? z2(i) : 0;
            xw9 xw9Var6 = this.V3;
            if (xw9Var6 != null) {
                xw9Var6.d();
            }
            this.U3 = true;
            if (z5) {
                if (z23 != 0) {
                    v2.b(z23, x2, h2);
                }
                v2.a(i, x2, h2);
            } else {
                v2.b(i, x2, h2);
            }
            v2.f();
            v2.requestLayout();
            k4(i16);
            this.U3 = false;
            xw9 xw9Var7 = this.V3;
            if (xw9Var7 != null) {
                xw9Var7.h();
            }
            iy9Var.n();
            w4();
            return;
        }
        boolean J3 = J3();
        int i17 = xx9Var.p0;
        if (J3) {
            yv9 r4 = r4(i17);
            if (r4 == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = r4.length()), 0)) >= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                return;
            }
            boolean z6 = (r4.c(x, h) & i) == 0;
            int z24 = z6 ? z2(i) : 0;
            xw9 xw9Var8 = this.V3;
            if (xw9Var8 != null) {
                xw9Var8.d();
            }
            this.U3 = true;
            if (z6) {
                if (z24 != 0) {
                    r4.b(z24, x, h);
                }
                r4.a(i, x, h);
            } else {
                r4.b(i, x, h);
            }
            r4.f();
            r4.requestLayout();
            m4(i17);
            this.U3 = false;
            xw9 xw9Var9 = this.V3;
            if (xw9Var9 != null) {
                xw9Var9.h();
            }
            iy9Var.n();
            w4();
            return;
        }
        int i18 = xx9Var.s0;
        int i19 = xx9Var.r0;
        int i20 = xx9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.B4.size()) {
            return;
        }
        int i21 = i;
        boolean M3 = M3(i21, i17, i19, i18, i20);
        boolean z7 = !M3;
        int z25 = !M3 ? z2(i21) : 0;
        xw9 xw9Var10 = this.V3;
        if (xw9Var10 != null) {
            xw9Var10.d();
        }
        this.U3 = true;
        boolean z8 = false;
        int i22 = i17;
        while (i22 <= i18) {
            mm0 H4 = H4(i22);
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
                        g2a x22 = x2(i22);
                        if (x22 != null) {
                            bu4 styleDelegate = x22.getStyleDelegate();
                            if (M3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (z25 != 0) {
                                    styleDelegate.b(z25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            x22.getEditText().f();
                            x22.getEditText().requestLayout();
                            x22.w();
                            i2 = z25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(g2a.z(H4.b));
                            if (M3 || z25 == 0) {
                                i2 = z25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = z25;
                                i3 = max3;
                                i2a.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            i2a.o(spannableStringBuilder, i3, max4, i21, z7, null);
                            g2a.b(H4.b, spannableStringBuilder);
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
        this.U3 = i5;
        if (z9 && (xw9Var = this.V3) != null) {
            xw9Var.h();
        }
        iy9Var.n();
        if (z9) {
            w4();
        }
    }

    public final void f5(mm0 mm0Var, TL_iv.PageBlock pageBlock) {
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 == null) {
            return;
        }
        e5(mm0Var2, pageBlock, mm0Var2.c, mm0Var2.d, mm0Var2.e, mm0Var2.f);
    }

    public final void g2(Uri uri) {
        if (uri != null) {
            mm0 mm0Var = this.n4;
            String str = null;
            this.n4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                pj4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.D4;
            this.D4 = i - 1;
            Utilities.e.b(new dd5(this, uri, startsWith, str2, i, mm0Var));
        }
    }

    public final void g3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            ((g2a) J1).A();
        } else if (J1 instanceof lv9) {
            ((lv9) J1).d.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g4(View view) {
        ky9 ky9Var;
        yv9 editText;
        yv9 yv9Var;
        jy9 jy9Var = null;
        if (n2()) {
            boolean O3 = O3();
            xx9 xx9Var = this.z3;
            if (O3) {
                int i = xx9Var.p0;
                int i2 = xx9Var.q0;
                if (i2 == xx9Var.t0) {
                    editText = X4(i, i2);
                    yv9Var = editText;
                    if (yv9Var != null) {
                        int length = yv9Var.length();
                        ky9Var = this;
                        jy9Var = new jy9(ky9Var, yv9Var, le9.x(xx9Var.r0, xx9Var.u0, length, 0), le9.h(xx9Var.r0, xx9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xx9Var.p0);
                } else if (z3()) {
                    editText = v2(xx9Var.p0);
                } else if (J3()) {
                    editText = r4(xx9Var.p0);
                } else {
                    g2a P4 = P4();
                    if (P4 != null) {
                        editText = P4.getEditText();
                    }
                }
                yv9Var = editText;
                if (yv9Var != null) {
                }
            }
            if (jy9Var == null) {
                ky9Var.r3(false);
                ky9Var.t3.J(jy9Var, view);
                return;
            }
            return;
        }
        ky9Var = this;
        if (jy9Var == null) {
        }
    }

    public final void g5(mm0 mm0Var, int i) {
        if (mm0Var == null) {
            mm0Var = h5();
        }
        mm0 mm0Var2 = mm0Var;
        if (mm0Var2 == null) {
            return;
        }
        if (i == 0) {
            e5(mm0Var2, mm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mm0Var2.c);
        int max2 = i == 2 ? Math.max(1, mm0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = mm0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        e5(mm0Var2, pageBlock, max, max2, z, z && mm0Var2.f);
    }

    public yv9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof yv9) {
            return (yv9) findFocus;
        }
        return null;
    }

    public zy9 getMapDelegate() {
        return this.p4;
    }

    public View getOverlayView() {
        return this.A3;
    }

    public k4c getTextSelectionHelper() {
        return this.z3;
    }

    public final void h2(p07 p07Var) {
        ky9 ky9Var;
        String str = p07Var.h;
        if (str == null) {
            str = p07Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        boolean c = jz9.c(p07Var);
        mm0 mm0Var = new mm0((p07Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        mm0Var.g = X3(p07Var, str2);
        x3(mm0Var);
        nc7 nc7Var = mm0Var.g;
        if (c) {
            U4(mm0Var, nc7Var, p07Var);
            ky9Var = this;
        } else {
            ky9Var = this;
            ky9Var.V4(mm0Var, nc7Var, str2, p07Var.b, p07Var.F, p07Var.G, p07Var.E);
        }
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        ky9Var.t3.onContentChanged();
    }

    public final void h3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            g2a g2aVar = (g2a) J1;
            g2aVar.A();
            yv9 editText = g2aVar.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (J1 instanceof lv9) {
            lv9 lv9Var = (lv9) J1;
            lv9Var.d.P();
            yv9 editText2 = lv9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void h4() {
        int length;
        int x;
        int h;
        int length2;
        int x2;
        int h2;
        int length3;
        int x3;
        int h3;
        int length4;
        int x4;
        int h4;
        yv9 X4;
        int length5;
        int x5;
        int h5;
        boolean O3 = O3();
        iy9 iy9Var = this.t3;
        xx9 xx9Var = this.z3;
        if (O3) {
            int i = xx9Var.p0;
            int i2 = xx9Var.q0;
            if (i2 != xx9Var.t0 || (X4 = X4(i, i2)) == null || (x5 = le9.x(xx9Var.r0, xx9Var.u0, (length5 = X4.length()), 0)) >= (h5 = le9.h(xx9Var.r0, xx9Var.u0, length5, 0))) {
                return;
            }
            boolean h6 = i2a.h(X4.getText(), x5, h5);
            xw9 xw9Var = this.V3;
            if (h6) {
                if (xw9Var != null) {
                    xw9Var.d();
                }
                i2a.n(X4.getText(), x5, h5);
                X4.f();
                n4(i, i2);
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                iy9Var.n();
                w4();
                return;
            }
            if (xw9Var != null) {
                xw9Var.d();
            }
            if (i2a.g(X4.getText(), x5, h5)) {
                i2a.m(X4.getText(), x5, h5);
                X4.f();
                n4(i, i2);
                xw9 xw9Var3 = this.V3;
                if (xw9Var3 != null) {
                    xw9Var3.h();
                }
                w4();
            }
            X4.Y1 = x5;
            X4.Z1 = h5;
            r3(false);
            N4(X4);
            return;
        }
        if (B3()) {
            int i3 = xx9Var.p0;
            yv9 L2 = L2(i3);
            if (L2 == null || (x4 = le9.x(xx9Var.r0, xx9Var.u0, (length4 = L2.length()), 0)) >= (h4 = le9.h(xx9Var.r0, xx9Var.u0, length4, 0))) {
                return;
            }
            boolean h7 = i2a.h(L2.getText(), x4, h4);
            xw9 xw9Var4 = this.V3;
            if (h7) {
                if (xw9Var4 != null) {
                    xw9Var4.d();
                }
                i2a.n(L2.getText(), x4, h4);
                L2.f();
                l4(i3);
                xw9 xw9Var5 = this.V3;
                if (xw9Var5 != null) {
                    xw9Var5.h();
                }
                iy9Var.n();
                w4();
                return;
            }
            if (xw9Var4 != null) {
                xw9Var4.d();
            }
            if (i2a.g(L2.getText(), x4, h4)) {
                i2a.m(L2.getText(), x4, h4);
                L2.f();
                l4(i3);
                xw9 xw9Var6 = this.V3;
                if (xw9Var6 != null) {
                    xw9Var6.h();
                }
                w4();
            }
            L2.Y1 = x4;
            L2.Z1 = h4;
            r3(false);
            N4(L2);
            return;
        }
        if (z3()) {
            int i4 = xx9Var.p0;
            yv9 v2 = v2(i4);
            if (v2 == null || (x3 = le9.x(xx9Var.r0, xx9Var.u0, (length3 = v2.length()), 0)) >= (h3 = le9.h(xx9Var.r0, xx9Var.u0, length3, 0))) {
                return;
            }
            boolean h8 = i2a.h(v2.getText(), x3, h3);
            xw9 xw9Var7 = this.V3;
            if (h8) {
                if (xw9Var7 != null) {
                    xw9Var7.d();
                }
                i2a.n(v2.getText(), x3, h3);
                v2.f();
                k4(i4);
                xw9 xw9Var8 = this.V3;
                if (xw9Var8 != null) {
                    xw9Var8.h();
                }
                iy9Var.n();
                w4();
                return;
            }
            if (xw9Var7 != null) {
                xw9Var7.d();
            }
            if (i2a.g(v2.getText(), x3, h3)) {
                i2a.m(v2.getText(), x3, h3);
                v2.f();
                k4(i4);
                xw9 xw9Var9 = this.V3;
                if (xw9Var9 != null) {
                    xw9Var9.h();
                }
                w4();
            }
            v2.Y1 = x3;
            v2.Z1 = h3;
            r3(false);
            N4(v2);
            return;
        }
        if (J3()) {
            int i5 = xx9Var.p0;
            yv9 r4 = r4(i5);
            if (r4 == null || (x2 = le9.x(xx9Var.r0, xx9Var.u0, (length2 = r4.length()), 0)) >= (h2 = le9.h(xx9Var.r0, xx9Var.u0, length2, 0))) {
                return;
            }
            boolean h9 = i2a.h(r4.getText(), x2, h2);
            xw9 xw9Var10 = this.V3;
            if (h9) {
                if (xw9Var10 != null) {
                    xw9Var10.d();
                }
                i2a.n(r4.getText(), x2, h2);
                r4.f();
                m4(i5);
                xw9 xw9Var11 = this.V3;
                if (xw9Var11 != null) {
                    xw9Var11.h();
                }
                iy9Var.n();
                w4();
                return;
            }
            if (xw9Var10 != null) {
                xw9Var10.d();
            }
            if (i2a.g(r4.getText(), x2, h2)) {
                i2a.m(r4.getText(), x2, h2);
                r4.f();
                m4(i5);
                xw9 xw9Var12 = this.V3;
                if (xw9Var12 != null) {
                    xw9Var12.h();
                }
                w4();
            }
            r4.Y1 = x2;
            r4.Z1 = h2;
            r3(false);
            N4(r4);
            return;
        }
        g2a P4 = P4();
        if (P4 == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = P4.getEditText().length()), 0)) >= (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
            return;
        }
        boolean h10 = i2a.h(P4.getEditText().getText(), x, h);
        xw9 xw9Var13 = this.V3;
        if (h10) {
            if (xw9Var13 != null) {
                xw9Var13.d();
            }
            i2a.n(P4.getEditText().getText(), x, h);
            P4.getEditText().f();
            P4.w();
            xw9 xw9Var14 = this.V3;
            if (xw9Var14 != null) {
                xw9Var14.h();
            }
            iy9Var.n();
            w4();
            return;
        }
        if (xw9Var13 != null) {
            xw9Var13.d();
        }
        if (i2a.g(P4.getEditText().getText(), x, h)) {
            i2a.m(P4.getEditText().getText(), x, h);
            P4.getEditText().f();
            P4.w();
            xw9 xw9Var15 = this.V3;
            if (xw9Var15 != null) {
                xw9Var15.h();
            }
            w4();
        }
        yv9 editText = P4.getEditText();
        editText.Y1 = x;
        editText.Z1 = h;
        r3(false);
        N4(P4.getEditText());
    }

    public final mm0 h5() {
        xx9 xx9Var;
        int i;
        mm0 T2 = T2();
        return (T2 == null && (xx9Var = this.z3) != null && xx9Var.w() && (i = xx9Var.p0) == xx9Var.s0) ? H4(i) : T2;
    }

    public final void i2(t1a t1aVar) {
        t1a t1aVar2 = this.u4;
        if (t1aVar2 != null && t1aVar2 != t1aVar) {
            LinkedHashSet linkedHashSet = t1aVar2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                t1aVar2.w.invalidate();
                t1aVar2.v();
            }
        }
        this.u4 = t1aVar;
        this.O3 = false;
        this.x4 = -1;
        this.w4 = -1;
        t1aVar.setCellSelectionListener(this.y4);
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w()) {
            xx9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void i3(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof g2a) {
            g2a g2aVar = (g2a) J1;
            g2aVar.A();
            g2aVar.getEditText().setSelection(0);
        } else if (J1 instanceof lv9) {
            lv9 lv9Var = (lv9) J1;
            lv9Var.d.P();
            lv9Var.getEditText().setSelection(0);
        }
    }

    public final void i4() {
        yv9 editText;
        Runnable ax9Var;
        int length;
        final int x;
        final int h;
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (O3()) {
            int i = xx9Var.p0;
            int i2 = xx9Var.q0;
            if (i2 != xx9Var.t0) {
                return;
            }
            editText = X4(i, i2);
            ax9Var = new hx9(this, i, i2, (byte) 1);
        } else if (B3()) {
            int i3 = xx9Var.p0;
            editText = L2(i3);
            ax9Var = new zw9(this, i3, b2);
        } else if (z3()) {
            int i4 = xx9Var.p0;
            editText = v2(i4);
            ax9Var = new zw9(this, i4, b);
        } else if (J3()) {
            int i5 = xx9Var.p0;
            editText = r4(i5);
            ax9Var = new zw9(this, i5, (byte) 2);
        } else {
            g2a P4 = P4();
            if (P4 == null) {
                return;
            }
            editText = P4.getEditText();
            ax9Var = new ax9(P4, b2);
        }
        final yv9 yv9Var = editText;
        final Runnable runnable = ax9Var;
        if (yv9Var == null || (x = le9.x(xx9Var.r0, xx9Var.u0, (length = yv9Var.length()), 0)) > (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
            return;
        }
        Editable text = yv9Var.getText();
        int i6 = cy6.h;
        String str = null;
        if (text != null) {
            cy6[] cy6VarArr = (cy6[]) text.getSpans(x, h, cy6.class);
            if (cy6VarArr.length > 0) {
                str = cy6VarArr[0].a;
            }
        }
        if (str == null) {
            str = yv9Var.getText().subSequence(x, h).toString();
        }
        final float M = cm.M(hwa.S0 + 4);
        int i7 = j6c.A6;
        f6c f6cVar = this.s3;
        final int u0 = j6c.u0(i7, f6cVar);
        ta2.o0(getContext(), str, new yvc() { // from class: mx9
            @Override // yvc
            public final void a(Object obj) {
                cy6 a;
                String str2 = (String) obj;
                ky9 ky9Var = ky9.this;
                ky9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = cy6.a(str2, u0, M)) == null) {
                    return;
                }
                xw9 xw9Var = ky9Var.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                xx9 xx9Var2 = ky9Var.z3;
                if (xx9Var2 != null) {
                    xx9Var2.e(false);
                }
                yv9 yv9Var2 = yv9Var;
                yv9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = yv9Var2.getText();
                int max = Math.max(0, Math.min(x, text2.length()));
                text2.replace(max, Math.max(max, Math.min(h, text2.length())), spannableString);
                runnable.run();
                xw9 xw9Var2 = ky9Var.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
                }
                ky9Var.t3.onContentChanged();
                int min = Math.min(max + 1, yv9Var2.length());
                yv9Var2.P();
                ky9Var.post(new lx9(yv9Var2, min, (byte) 3));
            }
        }, f6cVar);
    }

    public final void i5(float f, float f2) {
        TL_iv.pageTableCell o;
        t1a t1aVar = this.u4;
        if (!this.N3 || t1aVar == null || this.J3 != t1aVar || (o = t1aVar.o((int) ((f - t1aVar.getLeft()) - getLeft()), (int) ((f2 - t1aVar.getTop()) - getTop()))) == null || o == this.Q3) {
            return;
        }
        this.Q3 = o;
        t1aVar.y(this.P3, o);
    }

    public final by9 j2() {
        int i;
        int i2;
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w() || J3()) {
            return null;
        }
        mm0 H4 = H4(xx9Var.p0);
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(xx9Var.s0));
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
            mm0 mm0Var = (mm0) arrayList.get(i3);
            if (mm0Var.i || A3(mm0Var)) {
                return null;
            }
        }
        return new by9(this, i, i2, xx9Var.r0, xx9Var.u0);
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
        ky9 ky9Var;
        HashMap hashMap;
        ArrayList E42;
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
            xx9 xx9Var = this.z3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    E42 = E4(ry9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    ky9Var = this;
                }
                if (!E42.isEmpty()) {
                    ArrayList arrayList = this.x3;
                    ky9Var = this;
                    try {
                        if (ky9Var.S4(arrayList.indexOf(H4(xx9Var.p0)), arrayList.indexOf(H4(xx9Var.s0)), xx9Var.r0, xx9Var.u0, E42)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            ky9Var.y3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        pj4.g(e, true);
                        coerceToText = itemAt.coerceToText(ky9Var.getContext());
                        if (coerceToText == null) {
                        }
                        ky9Var.Z1(xx9Var.p0, xx9Var.r0, xx9Var.s0, xx9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(ky9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    ky9Var.Z1(xx9Var.p0, xx9Var.r0, xx9Var.s0, xx9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            ky9Var = this;
            coerceToText = itemAt.coerceToText(ky9Var.getContext());
            if (coerceToText == null) {
            }
            ky9Var.Z1(xx9Var.p0, xx9Var.r0, xx9Var.s0, xx9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        xx9 xx9Var2 = this.z3;
        if (!isEmpty) {
        }
        ky9Var = this;
        coerceToText = itemAt.coerceToText(ky9Var.getContext());
        if (coerceToText == null) {
        }
        ky9Var.Z1(xx9Var2.p0, xx9Var2.r0, xx9Var2.s0, xx9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void j5() {
        g2a g2aVar;
        mm0 mm0Var;
        d2a d2aVar;
        ln9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.k3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof g2a) && (mm0Var = (g2aVar = (g2a) childAt).y) != null && (d2aVar = g2aVar.H) != null) {
                g2aVar.d(mm0Var, d2aVar, g2aVar.I);
            }
        }
        post(new fx9(this, itemAnimator, b));
    }

    public final int k2(int i) {
        yv9 L2 = L2(i);
        if (L2 != null) {
            return L2.length();
        }
        g2a x2 = x2(i);
        if (x2 != null) {
            return x2.getEditText().length();
        }
        mm0 H4 = H4(i);
        if (H4 == null) {
            return 0;
        }
        return g2a.y(H4.b).length();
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
        t1a X2;
        int i2;
        t1a t1aVar;
        l1a l1aVar;
        mm0 mm0Var;
        int indexOf;
        boolean z2;
        int i3;
        yv9 V3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        g2a g2aVar;
        mm0 Y3;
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
        mm0 T2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        xw9 xw9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        xx9 xx9Var = this.z3;
        boolean w = xx9Var.w();
        if (isCtrlPressed && !isAltPressed && (xw9Var = this.V3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    xw9Var.k();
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
            xx9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = xx9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                m5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = xx9Var.q();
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
        ArrayList arrayList2 = this.x3;
        if (!w && isShiftPressed && y3(keyCode) && (T2 = T2()) != null && (indexOf2 = arrayList2.indexOf(T2)) >= 0) {
            View J1 = J1(T2);
            if (J1 instanceof g2a) {
                g2a g2aVar2 = (g2a) J1;
                yv9 editText = g2aVar2.getEditText();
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
                                    mm0 mm0Var2 = (mm0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        xx9Var.W(i22, g2a.y(((mm0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (xx9Var.i0(g2aVar2, 0, max, length2)) {
                                                KeyEvent.Callback J12 = J1(mm0Var2);
                                                if (J12 instanceof j4c) {
                                                    xx9Var.a0(0, 0, (j4c) J12);
                                                    break;
                                                } else {
                                                    B0(i21);
                                                    post(new ex9(this, mm0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (xx9Var.i0(g2aVar2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback J13 = J1(mm0Var2);
                                            if (J13 instanceof j4c) {
                                                xx9Var.a0(0, J13 instanceof g2a ? ((g2a) J13).getEditText().length() : 0, (j4c) J13);
                                                break;
                                            } else {
                                                B0(i21);
                                                post(new ex9(this, mm0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && y3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = xx9Var.B0;
                                        int i26 = xx9Var.D0;
                                        int i27 = xx9Var.C0;
                                        int i28 = xx9Var.p0;
                                        int i29 = xx9Var.q0;
                                        int i30 = xx9Var.r0;
                                        int i31 = xx9Var.s0;
                                        int i32 = xx9Var.t0;
                                        int i33 = xx9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View J4 = J4(i28);
                                        if (J4 != null) {
                                            if (J4 instanceof t1a) {
                                                t1a t1aVar2 = (t1a) J4;
                                                k1c model = t1aVar2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        yv9 m = t1aVar2.m(i34);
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
                                                                                    yv9 m2 = t1aVar2.m(i15);
                                                                                    Layout layout5 = m2 != null ? m2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = t1aVar2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, k1c.o(pagetablecell2)) + b4;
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
                                                                            yv9 m3 = t1aVar2.m(i40);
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
                                                if (J4 instanceof g2a) {
                                                    Layout layout7 = ((g2a) J4).getEditText().getLayout();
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
                                                    if ((J4 instanceof pv9) || (J4 instanceof hz9) || (J4 instanceof tu9) || (J4 instanceof bz9) || (J4 instanceof dz9)) {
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
                                                    B0(i11);
                                                }
                                                KeyEvent.Callback J42 = J4(i11);
                                                if (J42 instanceof j4c) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = xx9Var.a0(i12, i10, (j4c) J42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new wo2(this, i11, i12, i10, (byte) 2));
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
                                        this.B3 = z6 ? xx9Var.s0 : xx9Var.p0;
                                        this.C3 = z6 ? xx9Var.u0 : xx9Var.r0;
                                        this.D3 = z6 ? xx9Var.t0 : xx9Var.q0;
                                        xx9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!xx9Var.Z() && !c5())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof t1a) {
                                                        t1aVar = (t1a) childAt;
                                                        if (!t1aVar.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    t1aVar = null;
                                                }
                                            }
                                            ksc kscVar = this.k3;
                                            if (t1aVar == null) {
                                                int indexOf3 = arrayList.indexOf(t1aVar.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!t1aVar.t()) {
                                                            int W2 = W2(indexOf3 + 1, 1);
                                                            if (W2 < 0) {
                                                                mm0 mm0Var3 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mm0Var3);
                                                                kscVar.O(false);
                                                                post(new ex9(this, mm0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new ex9(this, (mm0) arrayList.get(W2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int W22 = W2(indexOf3 - 1, -1);
                                                        if (W22 >= 0) {
                                                            post(new ex9(this, (mm0) arrayList.get(W22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof l1a) {
                                                            l1aVar = (l1a) childAt2;
                                                            if (!l1aVar.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        l1aVar = null;
                                                    }
                                                }
                                                if (l1aVar != null) {
                                                    yv9 yv9Var = l1aVar.r;
                                                    int indexOf4 = this.B4.indexOf(l1aVar.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = yv9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(yv9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            mm0 Y32 = Y3(indexOf4 + i5, i5);
                                                            if (Y32 == null) {
                                                                mm0 mm0Var4 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mm0Var4);
                                                                kscVar.O(false);
                                                                post(new ex9(this, mm0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new ex9(this, Y32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (Y3 = Y3(indexOf4 - 1, -1)) != null) {
                                                            post(new ex9(this, Y3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof g2a) {
                                                                g2aVar = (g2a) childAt3;
                                                                if (g2aVar.getEditText().isFocused() || (g2aVar.l() && g2aVar.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof ev9) {
                                                                ev9 ev9Var = (ev9) childAt3;
                                                                if (ev9Var.getCaptionEditText().isFocused()) {
                                                                    mm0Var = ev9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof lv9) {
                                                                    lv9 lv9Var = (lv9) childAt3;
                                                                    if (lv9Var.getEditText().isFocused()) {
                                                                        mm0Var = lv9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            mm0Var = null;
                                                        }
                                                    }
                                                    mm0Var = g2aVar.getRow();
                                                    if (mm0Var != null && (indexOf = arrayList.indexOf(mm0Var)) >= 0) {
                                                        View J14 = J1(mm0Var);
                                                        boolean z8 = J14 instanceof g2a;
                                                        if (z8) {
                                                            final g2a g2aVar3 = (g2a) J14;
                                                            yv9 yv9Var2 = g2aVar3.f;
                                                            yv9 yv9Var3 = g2aVar3.h;
                                                            if (g2aVar3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!yv9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = g2aVar3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = yv9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(yv9Var2.getSelectionEnd(), yv9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (yv9Var3.getVisibility() != 0) {
                                                                            yv9Var3.setVisibility(i4);
                                                                            g2aVar3.requestLayout();
                                                                        }
                                                                        yv9Var3.P();
                                                                        final byte b5 = 1;
                                                                        yv9Var3.post(new Runnable() { // from class: x1a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                g2a g2aVar4 = g2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        yv9 yv9Var4 = g2aVar4.f;
                                                                                        Layout layout11 = yv9Var4.getLayout();
                                                                                        int length5 = yv9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        yv9Var4.setSelection(Math.max(0, Math.min(length5, yv9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        yv9 yv9Var5 = g2aVar4.h;
                                                                                        Layout layout12 = yv9Var5.getLayout();
                                                                                        int length6 = yv9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        yv9Var5.setSelection(Math.max(0, Math.min(length6, yv9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (yv9Var3.isFocused() && ((layout2 = g2aVar3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(g2aVar3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = yv9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(yv9Var3.getSelectionEnd(), yv9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        yv9Var2.P();
                                                                        yv9Var2.post(new Runnable() { // from class: x1a
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                g2a g2aVar4 = g2aVar3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        yv9 yv9Var4 = g2aVar4.f;
                                                                                        Layout layout112 = yv9Var4.getLayout();
                                                                                        int length5 = yv9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        yv9Var4.setSelection(Math.max(0, Math.min(length5, yv9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        yv9 yv9Var5 = g2aVar4.h;
                                                                                        Layout layout12 = yv9Var5.getLayout();
                                                                                        int length6 = yv9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        yv9Var5.setSelection(Math.max(0, Math.min(length6, yv9Var5.length())));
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
                                                                    g2a g2aVar4 = (g2a) J14;
                                                                    V3 = (g2aVar4.l() && g2aVar4.h.isFocused()) ? g2aVar4.getAuthorEditText() : g2aVar4.getEditText();
                                                                }
                                                                if (V3 != null && (layout = V3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(V3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            mm0 Y1 = Y1(mm0Var, -1);
                                                                            if (Y1 != null) {
                                                                                post(new ex9(this, Y1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int W23 = W2(i3 - 1, -1);
                                                                                if (W23 >= 0) {
                                                                                    post(new ex9(this, (mm0) arrayList.get(W23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        mm0 Y12 = Y1(mm0Var, 1);
                                                                        if (Y12 != null) {
                                                                            post(new ex9(this, Y12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int W24 = W2(i3 + 1, 1);
                                                                            if (W24 < 0) {
                                                                                mm0 mm0Var5 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(mm0Var5);
                                                                                kscVar.O(false);
                                                                                post(new ex9(this, mm0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new ex9(this, (mm0) arrayList.get(W24), (byte) 11));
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
                                            if (findFocus instanceof yv9) {
                                                if ((X2 = X2((r3 = (yv9) findFocus))) != null) {
                                                    if (findFocus != X2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = xx9Var.p0;
                                            int i47 = xx9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    mm0 H4 = H4(i46);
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
                                    mm0 mm0Var22 = (mm0) arrayList2.get(i21);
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
                                        ksc kscVar2 = this.k3;
                                        if (t1aVar == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof yv9) && (X2 = X2((r3 = (yv9) findFocus))) != null) {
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
        if (J4 instanceof ev9) {
            ((ev9) J4).b();
        }
    }

    public final void k5(mm0 mm0Var, String str) {
        mm0 mm0Var2;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
                }
                pageblockpreformatted.language = str;
                g2a x2 = x2(this.x3.indexOf(mm0Var));
                if (x2 != null && (mm0Var2 = x2.y) != null) {
                    x2.J(mm0Var2.b, true);
                    x2.L = null;
                    x2.B();
                }
                xw9 xw9Var2 = this.V3;
                if (xw9Var2 != null) {
                    xw9Var2.h();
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
        mm0 row;
        int i;
        t1a t1aVar;
        int action = motionEvent.getAction();
        byte b = 2;
        xx9 xx9Var = this.z3;
        View view = null;
        if (action == 0) {
            this.H3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.I3 = y;
            this.L3 = false;
            this.M3 = false;
            int i2 = (int) this.H3;
            int top = ((int) y) - getTop();
            t1a t1aVar2 = this.u4;
            if (t1aVar2 == null) {
                t1aVar2 = U2();
            }
            if (t1aVar2 != null && t1aVar2.getParent() == this) {
                int left = i2 - t1aVar2.getLeft();
                int top2 = top - t1aVar2.getTop();
                if (t1aVar2.r(left, top2) >= 0 || t1aVar2.p(left, top2) >= 0) {
                    view = t1aVar2;
                    this.J3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = xx9Var.w() && eventTime - this.R3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.H3 - this.S3) <= ((float) cm.M(24.0f)) && Math.abs(this.I3 - this.T3) <= ((float) cm.M(24.0f));
                    this.R3 = eventTime;
                    float f = this.H3;
                    this.S3 = f;
                    float f2 = this.I3;
                    this.T3 = f2;
                    if (!z && d5(this.J3, f, f2)) {
                        this.M3 = true;
                        this.R3 = 0L;
                        stb stbVar = xx9Var.m0;
                        if (!xx9Var.w()) {
                            return true;
                        }
                        xx9Var.i = false;
                        xx9Var.R = false;
                        xx9Var.k = false;
                        v4c v4cVar = xx9Var.C;
                        if (v4cVar != null) {
                            v4cVar.invalidate();
                        }
                        cm.r(stbVar);
                        cm.f3(stbVar);
                        return true;
                    }
                    if (this.J3 != null) {
                        Runnable runnable = this.K3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        la2 la2Var = new la2(this, b);
                        this.K3 = la2Var;
                        postDelayed(la2Var, ViewConfiguration.getLongPressTimeout());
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
            this.J3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (xx9Var.w()) {
            }
            this.R3 = eventTime2;
            float f3 = this.H3;
            this.S3 = f3;
            float f22 = this.I3;
            this.T3 = f22;
            if (!z) {
            }
            if (this.J3 != null) {
            }
        } else {
            if (action == 1) {
                Runnable runnable2 = this.K3;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.K3 = null;
                }
                if (this.N3) {
                    i5(motionEvent.getX(), motionEvent.getY());
                    t1a t1aVar3 = this.u4;
                    if (this.N3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.N3 = false;
                    this.P3 = null;
                    this.Q3 = null;
                    this.O3 = t1aVar3 != null && t1aVar3.getSelectedCells().size() > 1;
                    if (t1aVar3 != null && !t1aVar3.L.isEmpty()) {
                        O4(t1aVar3);
                    }
                    this.J3 = null;
                    this.M3 = false;
                    return true;
                }
                if (!this.L3 && !this.M3) {
                    View view2 = this.J3;
                    if (view2 instanceof t1a) {
                        if (m3((t1a) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.J3 = null;
                            this.M3 = false;
                            return false;
                        }
                    }
                }
                if (!this.L3 && !this.M3 && (t1aVar = this.u4) != null) {
                    View view3 = this.J3;
                    if (view3 == t1aVar) {
                        t1a t1aVar4 = (t1a) view3;
                        TL_iv.pageTableCell o = t1aVar4.o((int) ((motionEvent.getX() - t1aVar4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - t1aVar4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.w4 >= 0 || this.x4 >= 0) {
                                P2();
                            } else {
                                LinkedHashSet linkedHashSet = t1aVar4.L;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                t1aVar4.w.invalidate();
                                t1aVar4.v();
                            }
                        }
                    } else if (view3 != null) {
                        P2();
                    }
                }
                boolean z2 = this.L3;
                ksc kscVar = this.k3;
                ArrayList arrayList = this.x3;
                if (!z2 && !this.M3 && this.J3 == null && !xx9Var.w() && this.u4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int y3 = ny6.y(60.0f, view4.getHeight(), Math.max(Math.max(this.c4, this.a4), this.b4));
                        if (y2 >= paddingTop && y2 <= y3) {
                            mm0 mm0Var = arrayList.isEmpty() ? null : (mm0) y40.g(1, arrayList);
                            if (mm0Var == null || !mm0Var.k.isEmpty() || H3(mm0Var.b) || mm0Var.i || A3(mm0Var) || N2(mm0Var.b)) {
                                xw9 xw9Var = this.V3;
                                if (xw9Var != null) {
                                    xw9Var.d();
                                }
                                mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(mm0Var2);
                                kscVar.O(false);
                                xw9 xw9Var2 = this.V3;
                                if (xw9Var2 != null) {
                                    xw9Var2.h();
                                }
                                post(new ex9(this, mm0Var2, (byte) 18));
                            } else {
                                h3(mm0Var);
                            }
                        }
                    }
                }
                if (!this.L3 && !this.M3 && this.J3 == null && !xx9Var.w() && this.u4 == null) {
                    float x2 = motionEvent.getX();
                    float y4 = motionEvent.getY();
                    if (this.d4 && x2 >= getLeft() && x2 <= getRight()) {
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
                            if (y4 >= cm.M(60.0f) + getTop() && y4 <= i) {
                                mm0 mm0Var3 = arrayList.isEmpty() ? null : (mm0) arrayList.get(0);
                                if (mm0Var3 == null || H3(mm0Var3.b) || mm0Var3.i || A3(mm0Var3) || N2(mm0Var3.b)) {
                                    xw9 xw9Var3 = this.V3;
                                    if (xw9Var3 != null) {
                                        xw9Var3.d();
                                    }
                                    mm0 mm0Var4 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, mm0Var4);
                                    kscVar.O(false);
                                    xw9 xw9Var4 = this.V3;
                                    if (xw9Var4 != null) {
                                        xw9Var4.h();
                                    }
                                    post(new ex9(this, mm0Var4, (byte) 15));
                                } else {
                                    i3(mm0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.L3 && !this.M3 && (this.J3 instanceof dz9) && !xx9Var.w() && this.u4 == null && (row = ((dz9) this.J3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        ta2.o0(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new tv9(this, pageblockmath, b), this.s3);
                    }
                }
                this.J3 = null;
                this.M3 = false;
                return false;
            }
            if (action == 2) {
                if (this.N3 && this.J3 == this.u4) {
                    i5(motionEvent.getX(), motionEvent.getY());
                    this.L3 = true;
                    return true;
                }
                float x3 = motionEvent.getX() - this.H3;
                float y5 = motionEvent.getY() - this.I3;
                if ((y5 * y5) + (x3 * x3) > cm.M(8.0f) * cm.M(8.0f)) {
                    this.L3 = true;
                    Runnable runnable3 = this.K3;
                    if (runnable3 != null) {
                        removeCallbacks(runnable3);
                        this.K3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable4 = this.K3;
                if (runnable4 != null) {
                    removeCallbacks(runnable4);
                    this.K3 = null;
                }
                if (this.N3) {
                    P2();
                }
                this.J3 = null;
                this.M3 = false;
                return false;
            }
        }
        return false;
    }

    public final void l4(int i) {
        mm0 H4 = H4(i);
        yv9 L2 = L2(i);
        if (!A3(H4) || L2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) H4.b).title = i2a.f(L2.getText());
    }

    public final TL_iv.PageBlock m2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mm0 mm0Var;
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
            ky9 ky9Var = this;
            ArrayList arrayList2 = ky9Var.x3;
            mm0 mm0Var2 = (mm0) arrayList2.get(i9);
            if (mm0Var2.k.size() > i8 || (i5 = mm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((mm0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean H3 = H3(mm0Var2.b);
            if (H3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = mm0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (H3) {
                M2(mm0Var2, arrayList3);
            }
            while (i11 < i7) {
                mm0 mm0Var3 = (mm0) arrayList2.get(i11);
                if (mm0Var3.k.size() > i8) {
                    break;
                }
                mm0Var = mm0Var2;
                int i12 = mm0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (mm0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        ky9 ky9Var2 = ky9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock m2 = ky9Var2.m2(i6, i12, i7, i8, z2, iArr2);
                        if (m2 != null) {
                            arrayList.add(m2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        ky9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mm0Var2 = mm0Var;
                        arrayList3 = arrayList;
                    } else if (H3(mm0Var3.b)) {
                        M2(mm0Var3, arrayList3);
                        i11++;
                        mm0Var2 = mm0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mm0Var = mm0Var2;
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
                    tL_pageListOrderedItemBlocks.num = fr1.o(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = mm0Var.e;
                    tL_pageListOrderedItemBlocks.checked = mm0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = mm0Var.e;
                    tL_pageListItemBlocks.checked = mm0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = fr1.o(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = mm0Var.e;
                tL_pageListOrderedItemText.checked = mm0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = mm0Var.e;
                tL_pageListItemText.checked = mm0Var.f;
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
    public final boolean m3(t1a t1aVar, int i, int i2) {
        k1c k1cVar;
        k1c k1cVar2;
        int r = t1aVar.r(i, i2);
        LinkedHashSet linkedHashSet = t1aVar.L;
        v1a v1aVar = t1aVar.w;
        if (r >= 0) {
            int r2 = (v1aVar.v() && r == v1aVar.k()) ? v1aVar.r() : r;
            if (t1aVar == this.u4 && (k1cVar2 = t1aVar.J) != null && r >= 0 && r2 >= r && r2 < k1cVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        k1c k1cVar3 = t1aVar.J;
                        if (i4 < k1cVar3.c) {
                            if (!linkedHashSet.contains(k1cVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                O4(t1aVar);
                return true;
            }
            i2(t1aVar);
            k1c k1cVar4 = t1aVar.J;
            if (k1cVar4 != null && r >= 0 && r2 >= r && r2 < k1cVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        k1c k1cVar5 = t1aVar.J;
                        if (i6 < k1cVar5.c) {
                            TL_iv.pageTableCell pagetablecell = k1cVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                v1aVar.invalidate();
                t1aVar.v();
            }
            this.w4 = r;
            return true;
        }
        int p = t1aVar.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (v1aVar.u() && p == v1aVar.j()) ? v1aVar.q() : p;
        if (t1aVar == this.u4 && (k1cVar = t1aVar.J) != null && p >= 0 && q >= p && q < k1cVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    k1c k1cVar6 = t1aVar.J;
                    if (i8 < k1cVar6.b) {
                        if (!linkedHashSet.contains(k1cVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            O4(t1aVar);
            return true;
        }
        i2(t1aVar);
        k1c k1cVar7 = t1aVar.J;
        if (k1cVar7 != null && p >= 0 && q >= p && q < k1cVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    k1c k1cVar8 = t1aVar.J;
                    if (i10 < k1cVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = k1cVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            v1aVar.invalidate();
            t1aVar.v();
        }
        this.x4 = p;
        return true;
    }

    public final void m4(int i) {
        View J4 = J4(i);
        if (J4 instanceof g2a) {
            ((g2a) J4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        pj4.g(r0, r3);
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
    public final void m5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        xx9 xx9Var = this.z3;
        mm0 H4 = H4(xx9Var.p0);
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(H4);
        int indexOf2 = arrayList.indexOf(H4(xx9Var.s0));
        int i4 = xx9Var.r0;
        int i5 = xx9Var.u0;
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
                    HashMap hashMap = this.y3;
                    StringBuilder sb = new StringBuilder();
                    zr4 zr4Var = new zr4((byte) 1);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    ry9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, zr4Var, false, 0, hashMap);
                    zr4Var.b(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        iz9.a(D2(i2, i7), C2(i2, i7));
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
                HashMap hashMap2 = this.y3;
                StringBuilder sb2 = new StringBuilder();
                zr4 zr4Var2 = new zr4((byte) 1);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                ry9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, zr4Var2, false, 0, hashMap2);
                zr4Var2.b(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            pj4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean n2() {
        yv9 editText;
        int length;
        int x;
        int h;
        Editable text;
        xx9 xx9Var = this.z3;
        if (xx9Var != null && xx9Var.w() && xx9Var.p0 == xx9Var.s0) {
            if (O3()) {
                int i = xx9Var.p0;
                int i2 = xx9Var.q0;
                if (i2 == xx9Var.t0) {
                    editText = X4(i, i2);
                    if (editText != null && (x = le9.x(xx9Var.r0, xx9Var.u0, (length = editText.length()), 0)) < (h = le9.h(xx9Var.r0, xx9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && x < h) {
                            for (yy9 yy9Var : (yy9[]) text.getSpans(x, h, yy9.class)) {
                                if (text.getSpanStart(yy9Var) >= h || text.getSpanEnd(yy9Var) <= x) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (B3()) {
                    editText = L2(xx9Var.p0);
                } else if (z3()) {
                    editText = v2(xx9Var.p0);
                } else if (J3()) {
                    editText = r4(xx9Var.p0);
                } else {
                    g2a P4 = P4();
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
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                return false;
            }
            mm0 mm0Var = (mm0) arrayList.get(i);
            if (!g2a.y(mm0Var.b).isEmpty()) {
                break;
            }
            if (!G3(mm0Var.b)) {
                TL_iv.PageBlock pageBlock = mm0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (nc7 nc7Var : U3(mm0Var)) {
                if (nc7Var.b() || nc7Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = mm0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = mm0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = bz9.Q;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && Y4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = mm0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void n4(int i, int i2) {
        w1a m;
        View J4 = J4(i);
        if (J4 instanceof t1a) {
            t1a t1aVar = (t1a) J4;
            if (i2 == 0) {
                t1aVar.w();
                return;
            }
            TL_iv.pageTableCell g = t1aVar.g(i2);
            if (g == null || (m = t1aVar.getGrid().m(g)) == null) {
                return;
            }
            k1c.d(g, m.a.getText());
        }
    }

    public final boolean o2() {
        int[] M4 = M4();
        if (M4 == null) {
            return p2(G2());
        }
        for (int i = M4[0]; i <= M4[1]; i++) {
            if (p2((mm0) this.x3.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.Y3);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.Y3);
        this.m3 = false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.W3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View I = findFocus == null ? null : I(findFocus);
            if (I != null) {
                int M = (cm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new zw9(this, M, (byte) 3));
                }
            }
        }
        this.W3 = i5;
    }

    public final boolean p2(mm0 mm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mm0Var == null || (indexOf = (arrayList = this.x3).indexOf(mm0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        mm0 mm0Var2 = (mm0) arrayList.get(indexOf);
        if (mm0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = mm0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !F3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !q2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((mm0) arrayList.get(indexOf - 1)).c < mm0Var2.c) {
            return false;
        }
        return s3(indexOf);
    }

    public final boolean p3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = U3((mm0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((nc7) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void p4(yv9 yv9Var) {
        if (yv9Var == null) {
            return;
        }
        yv9Var.g2 = this.v3;
        yv9Var.setInlineButtonContext(this.r3);
        yv9Var.setInlineButtonClickListener(new jx9(this));
    }

    public final boolean q2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.x3;
        return i < arrayList.size() && H3(((mm0) arrayList.get(i)).b) && ((mm0) arrayList.get(i - 1)).c >= 1;
    }

    public final void q3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof g2a) {
                g2a g2aVar = (g2a) childAt;
                g2aVar.f.m();
                g2aVar.h.m();
            } else if (childAt instanceof t1a) {
                t1a t1aVar = (t1a) childAt;
                v1a v1aVar = t1aVar.w;
                t1aVar.r.m();
                for (int i2 = 0; i2 < v1aVar.getChildCount(); i2++) {
                    View childAt2 = v1aVar.getChildAt(i2);
                    if (childAt2 instanceof w1a) {
                        ((w1a) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof ev9) {
                ((ev9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof lv9) {
                ((lv9) childAt).getEditText().m();
            }
        }
    }

    public final int q4(int i) {
        Layout layout;
        View J4 = J4(i);
        if (!(J4 instanceof g2a) || (layout = ((g2a) J4).getEditText().getLayout()) == null) {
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
            if (s2((mm0) this.x3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void r3(boolean z) {
        xx9 xx9Var = this.z3;
        if (xx9Var != null) {
            if (z) {
                xx9Var.e(false);
            } else {
                cm.r(xx9Var.m0);
                xx9Var.t();
            }
        }
        if (z) {
            Y2();
        } else {
            q3();
        }
    }

    public final yv9 r4(int i) {
        View J4 = J4(i);
        if (J4 instanceof g2a) {
            return ((g2a) J4).getAuthorEditText();
        }
        return null;
    }

    public final boolean s2(mm0 mm0Var) {
        ArrayList arrayList;
        int indexOf;
        return mm0Var != null && (indexOf = (arrayList = this.x3).indexOf(mm0Var)) >= 0 && mm0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((mm0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean s3(int i) {
        return ((mm0) this.x3.get(i)).c + 1 <= ep7.s1(this.r3).q4.l0.f() + (-6);
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.v3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.d4 = z;
    }

    public void setFileRefParentObject(ug7 ug7Var) {
        this.u3 = ug7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Z3 = new ArrayList();
        ArrayList arrayList = this.x3;
        Z2(arrayList, pz9.b(charSequence), this.y3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Z3.add((mm0) arrayList.get(size));
        }
        this.k3.O(false);
    }

    public final boolean t2() {
        xw9 xw9Var = this.V3;
        if (xw9Var != null) {
            return xw9Var.e || !xw9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean t3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.x3;
            if (i < arrayList.size()) {
                mm0 mm0Var = (mm0) arrayList.get(i);
                if (z) {
                    if (mm0Var.c > 0) {
                        w2(i);
                        return true;
                    }
                } else if (mm0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = mm0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || F3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || q2(i)) && s3(i)) {
                        mm0 mm0Var2 = i > 0 ? (mm0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            mm0Var.c = mm0Var2.c;
                            mm0Var.d = mm0Var2.d > 0 ? 1 : 0;
                            mm0Var.e = false;
                            mm0Var.f = false;
                            return true;
                        }
                        mm0Var.c = 1;
                        if (mm0Var2 != null && mm0Var2.d > 0) {
                            i2 = 1;
                        }
                        mm0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mm0) arrayList.get(i - 1)).c >= mm0Var.c)) && s3(i)) {
                    mm0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void u2(mm0 mm0Var, nc7 nc7Var) {
        iy9 iy9Var = this.t3;
        IdentityHashMap identityHashMap = this.m4;
        IdentityHashMap identityHashMap2 = this.l4;
        if (nc7Var != null) {
            nz9 nz9Var = (nz9) identityHashMap2.remove(nc7Var);
            if (nz9Var != null) {
                nz9Var.b();
            }
            jz9 jz9Var = (jz9) identityHashMap.remove(nc7Var);
            if (jz9Var != null) {
                jz9Var.a();
            }
            xw9 xw9Var = this.V3;
            if (xw9Var != null) {
                xw9Var.d();
            }
            y4(mm0Var, nc7Var);
            xw9 xw9Var2 = this.V3;
            if (xw9Var2 != null) {
                xw9Var2.h();
            }
            iy9Var.onContentChanged();
            return;
        }
        for (nc7 nc7Var2 : U3(mm0Var)) {
            nz9 nz9Var2 = (nz9) identityHashMap2.remove(nc7Var2);
            if (nz9Var2 != null) {
                nz9Var2.b();
            }
            jz9 jz9Var2 = (jz9) identityHashMap.remove(nc7Var2);
            if (jz9Var2 != null) {
                jz9Var2.a();
            }
        }
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0) {
            xw9 xw9Var3 = this.V3;
            if (xw9Var3 != null) {
                xw9Var3.d();
            }
            arrayList.remove(indexOf);
            this.k3.O(true);
            xw9 xw9Var4 = this.V3;
            if (xw9Var4 != null) {
                xw9Var4.h();
            }
        }
        iy9Var.onContentChanged();
    }

    public final void u3(boolean z) {
        mm0 G2;
        int[] M4 = M4();
        if (M4 != null) {
            int i = M4[0];
            int i2 = M4[1];
            if (i != i2) {
                u4(i, i2, z);
                return;
            }
            G2 = (mm0) this.x3.get(i);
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
            ArrayList arrayList = this.x3;
            if (i2 < arrayList.size()) {
                xw9 xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.d();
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
                    mm0 mm0Var = (mm0) arrayList.get(i);
                    if (mm0Var.c >= 1 && (i == 0 || ((mm0) arrayList.get(i - 1)).c < mm0Var.c)) {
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
                    if (findFocus() instanceof yv9) {
                        a2();
                    } else {
                        this.k3.O(false);
                    }
                    xw9 xw9Var2 = this.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final yv9 v2(int i) {
        KeyEvent.Callback J4 = J4(i);
        if (J4 instanceof ev9) {
            return ((ev9) J4).getCaptionEditText();
        }
        return null;
    }

    public final void v3(mm0 mm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mm0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.y3.containsKey(l))) {
                mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                mm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = k1a.b;
                zqc M = zqc.M(k1a.class);
                M.H = mm0Var2;
                M.I = this.r4;
                arrayList2.add(M);
                this.B4.add(mm0Var2);
            }
        }
    }

    public final void v4(mm0 mm0Var) {
        View J1 = J1(mm0Var);
        if (J1 instanceof hz9) {
            hz9 hz9Var = (hz9) J1;
            ArrayList arrayList = hz9Var.H;
            if (hz9Var.a != null) {
                hz9Var.p();
                if (hz9Var.d0 >= arrayList.size()) {
                    hz9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                hz9Var.q(false);
                hz9Var.requestLayout();
                hz9Var.invalidate();
            }
        }
    }

    public final void w2(int i) {
        mm0 mm0Var;
        int i2;
        ArrayList arrayList = this.x3;
        mm0 mm0Var2 = (mm0) arrayList.get(i);
        int i3 = mm0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        mm0Var2.c = i4;
        if (i4 == 0) {
            mm0Var2.d = 0;
            mm0Var2.e = false;
            mm0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (mm0Var = (mm0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                mm0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w3() {
        xw9 xw9Var;
        xw9 xw9Var2 = this.V3;
        if (xw9Var2 != null) {
            xw9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        mm0 mm0Var = new mm0(pageblockdetails, 0, 0);
        mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        mm0 mm0Var3 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        mm0Var3.i = true;
        mm0 T2 = T2();
        ArrayList arrayList = this.x3;
        int indexOf = T2 != null ? arrayList.indexOf(T2) : -1;
        if (T2 != null) {
            TL_iv.PageBlock pageBlock = T2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && T2.g == null && !T2.i && g2a.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, mm0Var3);
                arrayList.add(indexOf, mm0Var2);
                arrayList.add(indexOf, mm0Var);
                this.k3.O(false);
                xw9Var = this.V3;
                if (xw9Var != null) {
                    xw9Var.h();
                }
                post(new ex9(this, mm0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, mm0Var3);
        arrayList.add(indexOf, mm0Var2);
        arrayList.add(indexOf, mm0Var);
        this.k3.O(false);
        xw9Var = this.V3;
        if (xw9Var != null) {
        }
        post(new ex9(this, mm0Var, (byte) 19));
    }

    public final void w4() {
        post(new la2(this, (byte) 3));
    }

    public final g2a x2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.j3.m(i);
        if (m instanceof g2a) {
            return (g2a) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x3(mm0 mm0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = mm0Var.k;
        mm0 T2 = T2();
        if (T2 == null) {
            T2 = this.o4;
        }
        ArrayList arrayList2 = this.x3;
        int indexOf3 = T2 != null ? arrayList2.indexOf(T2) : -1;
        if (indexOf3 < 0 || !(T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = hv9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) T2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.y3.put(Long.valueOf(a), richText);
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
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && T2.g == null && g2a.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, mm0Var);
                this.o4 = mm0Var;
                indexOf = arrayList2.indexOf(mm0Var);
                if (indexOf < arrayList2.size() - 1 || H3(((mm0) arrayList2.get(indexOf + 1)).b)) {
                    mm0 mm0Var2 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        mm0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, mm0Var2);
                }
                this.k3.O(!z);
                indexOf2 = arrayList2.indexOf(mm0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || H3(((mm0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new ex9(this, (mm0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, mm0Var);
        } else {
            arrayList2.add(mm0Var);
        }
        this.o4 = mm0Var;
        indexOf = arrayList2.indexOf(mm0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        mm0 mm0Var22 = new mm0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, mm0Var22);
        this.k3.O(!z);
        indexOf2 = arrayList2.indexOf(mm0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void x4(int i) {
        ArrayList arrayList = this.x3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mm0 mm0Var = (mm0) arrayList.get(max);
            if (mm0Var.c > 0) {
                View J1 = J1(mm0Var);
                if (J1 instanceof g2a) {
                    ((g2a) J1).F();
                }
            }
        }
    }

    public final void y2() {
        J2();
        this.w3 = null;
        this.n4 = null;
        this.o4 = null;
        this.V3 = new xw9(this.A4);
        I4();
        this.V3.j();
        iy9 iy9Var = this.t3;
        if (iy9Var != null) {
            iy9Var.R();
        }
    }

    public final void y4(mm0 mm0Var, nc7 nc7Var) {
        if (mm0Var == null) {
            return;
        }
        if (!E3(mm0Var.b)) {
            z4(mm0Var);
            return;
        }
        ArrayList j3 = j3(mm0Var.b);
        ArrayList arrayList = mm0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(nc7Var) : -1;
        if (indexOf >= 0) {
            mm0Var.h.remove(indexOf);
            if (j3 != null && indexOf < j3.size()) {
                j3.remove(indexOf);
            }
        }
        if (mm0Var.h.isEmpty()) {
            z4(mm0Var);
            return;
        }
        int size = mm0Var.h.size();
        ksc kscVar = this.k3;
        if (size != 1) {
            kscVar.O(true);
            v4(mm0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = mm0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) j3.get(0);
        mm0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        mm0Var.g = (nc7) mm0Var.h.get(0);
        mm0Var.h = null;
        kscVar.O(true);
        v4(mm0Var);
    }

    public final boolean z3() {
        int i;
        xx9 xx9Var = this.z3;
        if (xx9Var == null || !xx9Var.w() || (i = xx9Var.p0) != xx9Var.s0 || i < 0 || i >= this.B4.size()) {
            return false;
        }
        return J4(i) instanceof ev9;
    }

    public final void z4(mm0 mm0Var) {
        ArrayList arrayList = this.x3;
        int indexOf = arrayList.indexOf(mm0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.k3.O(true);
        }
    }
}
