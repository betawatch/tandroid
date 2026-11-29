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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class hl9 extends scc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public p82 G3;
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
    public uj9 R3;
    public int S3;
    public vi9 T3;
    public final r82 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public ml0 a4;
    public boolean b4;
    public final zk9 c4;
    public final fk9 d4;
    public final al9 e4;
    public final bl9 f4;
    public final cl9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public ml0 j4;
    public ml0 k4;
    public final dl9 l4;
    public final nk9 m4;
    public final int n3;
    public final ok9 n4;
    public final wqb o3;
    public final pk9 o4;
    public final fl9 p3;
    public final qk9 p4;
    public s67 q3;
    public po9 q4;
    public boolean r3;
    public bw5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final gk9 u4;
    public final vk9 v3;
    public final rk9 v4;
    public final npb w3;
    public final e29 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public td9 y4;
    public int z3;
    public int z4;

    public hl9(Context context, int i, wqb wqbVar, fl9 fl9Var) {
        super(context, i, 0, false, new tl8(r1, (byte) 12), new y89((Object) r1, (byte) 6), null, wqbVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new r82(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new zk9(this);
        this.d4 = new fk9(this);
        this.e4 = new al9(this);
        this.f4 = new bl9(this);
        this.g4 = new cl9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new dl9(this);
        this.m4 = new nk9(this);
        this.n4 = new ok9(this);
        this.o4 = new pk9(this);
        this.p4 = new qk9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new gk9(this);
        this.v4 = new rk9(this);
        e29 e29Var = new e29(this, (byte) 5);
        this.w4 = e29Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        hl9[] hl9VarArr = {this};
        this.n3 = i;
        this.o3 = wqbVar;
        this.p3 = fl9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        G1(new tl8(this, (byte) 13), false);
        setReorderLongPressEnabled(false);
        B1(true);
        vk9 vk9Var = new vk9(this, fl9Var);
        this.v3 = vk9Var;
        vk9Var.Q(this);
        vk9Var.z0 = this.f3;
        npb m = vk9Var.m(context);
        this.w3 = m;
        hm.B2(m);
        vk9Var.D = new xk9(this, fl9Var);
        j(new ck1(this, fl9Var, (byte) 11));
        this.R3 = new uj9(e29Var);
    }

    public static boolean A3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || z3(pageBlock);
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean D3(ml0 ml0Var) {
        return ml0Var != null && !ml0Var.i && !v3(ml0Var) && (ml0Var.b instanceof TL_iv.pageBlockParagraph) && ml0Var.c == 0 && ml0Var.d == 0 && !ml0Var.e && ml0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void H2(ml0 ml0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            n27 n27Var = ml0Var.g;
            if (n27Var == null || !n27Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = ml0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    ml0Var.b.caption.text = new TL_iv.textEmpty();
                    ml0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(ml0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            n27 n27Var2 = ml0Var.g;
            if (n27Var2 == null || !n27Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = ml0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    ml0Var.b.caption.text = new TL_iv.textEmpty();
                    ml0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(ml0Var.b);
                return;
            }
            return;
        }
        boolean z3 = z3(pageBlock);
        TL_iv.PageBlock pageBlock4 = ml0Var.b;
        if (z3) {
            ArrayList e3 = e3(pageBlock4);
            List P3 = P3(ml0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; e3 != null && i < e3.size() && i < P3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) e3.get(i);
                if (((n27) P3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        ai9.d(pageBlock5);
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
            if (ml0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = ml0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = ml0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            ai9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            n27 n27Var3 = ml0Var.g;
            if (n27Var3 == null || !n27Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = ml0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    ml0Var.b.caption.text = new TL_iv.textEmpty();
                    ml0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(ml0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            n27 n27Var4 = ml0Var.g;
            if (n27Var4 != null && (document = n27Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (n27Var4 == null || !n27Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = ml0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                ai9.d(pageBlock7);
                arrayList.add(ml0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = yl9.N;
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
            arrayList.add(ml0Var.b);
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
                            amb.c(pagetablecell, "");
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
        if (T4(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean I2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void J2(TL_iv.PageBlock pageBlock) {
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

    public static void L2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        Q1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    M2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new ml0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        Q1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        ml0 ml0Var = new ml0(pageBlock, i, i2);
                        ml0Var.e = z2;
                        ml0Var.f = z3;
                        arrayList.add(ml0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        Q1(arrayList, null, i, i2, z2, z3);
    }

    public static TL_iv.PageBlock L3(ml0 ml0Var, n27 n27Var) {
        boolean z3 = z3(ml0Var.b);
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (!z3) {
            return pageBlock;
        }
        ArrayList e3 = e3(pageBlock);
        ArrayList arrayList = ml0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(n27Var) : -1;
        if (indexOf < 0 || e3 == null || indexOf >= e3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) e3.get(indexOf);
    }

    public static void M2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    Q1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    L2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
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
                Q1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                L2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
    public static void M3(hl9[] hl9VarArr, ArrayList arrayList, ncc nccVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        hl9 hl9Var = hl9VarArr[0];
        if (hl9Var != null) {
            ArrayList arrayList3 = hl9Var.t3;
            hl9Var.X1();
            ArrayList arrayList4 = hl9Var.x4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                ml0 ml0Var = (ml0) arrayList3.get(i4);
                boolean z3 = ml0Var.i;
                ArrayList arrayList5 = ml0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new y01((byte) 1));
                    }
                    if (ml0Var.b instanceof TL_iv.pageBlockParagraph) {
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
            ml0 ml0Var2 = null;
            while (i8 < arrayList3.size()) {
                ml0 ml0Var3 = (ml0) arrayList3.get(i8);
                boolean z5 = ml0Var3.i;
                ArrayList arrayList7 = ml0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        te4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                nccVar.L();
                                i9 = 0;
                            }
                            int i12 = ki9.b;
                            ebc K = ebc.K(ki9.class);
                            K.H = ml0Var3;
                            arrayList.add(K);
                            arrayList4.add(ml0Var3);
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
                    if (v3(ml0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) ml0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    nccVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                nccVar.M();
                                i9 = i;
                            }
                            qk9 qk9Var = hl9Var.p4;
                            int i14 = ii9.b;
                            ebc K2 = ebc.K(ii9.class);
                            K2.H = ml0Var3;
                            K2.I = qk9Var;
                            arrayList.add(K2);
                            arrayList4.add(ml0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(ml0Var3);
                    } else if (i13 == 0) {
                        if (ml0Var2 != null) {
                            ArrayList arrayList8 = ml0Var2.k;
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
                                    if (num.intValue() >= 2 || i16 > 0 || hl9Var.u3.containsKey(l)) {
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
                        if (ml0Var2 != null) {
                            hl9Var.q3(ml0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                nccVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            nccVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = ml0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            fk9 fk9Var = hl9Var.d4;
                            int i17 = mi9.b;
                            ebc K3 = ebc.K(mi9.class);
                            K3.H = ml0Var3;
                            K3.I = fk9Var;
                            arrayList.add(K3);
                        } else if (B3(pageBlock)) {
                            al9 al9Var = hl9Var.e4;
                            int i18 = dm9.b;
                            ebc K4 = ebc.K(dm9.class);
                            K4.d = (int) ml0Var3.a;
                            K4.H = ml0Var3;
                            K4.I = al9Var;
                            arrayList.add(K4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = ml0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                bl9 bl9Var = hl9Var.f4;
                                int i19 = ph9.b;
                                ebc K5 = ebc.K(ph9.class);
                                K5.H = ml0Var3;
                                K5.I = bl9Var;
                                arrayList.add(K5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                cl9 cl9Var = hl9Var.g4;
                                int i20 = oi9.b;
                                ebc K6 = ebc.K(oi9.class);
                                K6.H = ml0Var3;
                                K6.I = cl9Var;
                                arrayList.add(K6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                dl9 dl9Var = hl9Var.l4;
                                int i21 = xl9.b;
                                ebc K7 = ebc.K(xl9.class);
                                K7.H = ml0Var3;
                                K7.I = dl9Var;
                                arrayList.add(K7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                nk9 nk9Var = hl9Var.m4;
                                int i22 = zl9.b;
                                ebc K8 = ebc.K(zl9.class);
                                K8.H = ml0Var3;
                                K8.I = nk9Var;
                                arrayList.add(K8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                pk9 pk9Var = hl9Var.o4;
                                int i23 = no9.b;
                                ebc K9 = ebc.K(no9.class);
                                K9.H = ml0Var3;
                                K9.I = pk9Var;
                                arrayList.add(K9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                zk9 zk9Var = hl9Var.c4;
                                int i24 = wh9.b;
                                ebc K10 = ebc.K(wh9.class);
                                K10.H = ml0Var3;
                                K10.I = zk9Var;
                                arrayList.add(K10);
                            } else {
                                ml0Var3.p = i8 == 0;
                                ml0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (ml0Var3.b instanceof TL_iv.pageBlockParagraph) && (((ml0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        rk9 rk9Var = hl9Var.v4;
                                        int i25 = ap9.b;
                                        ebc K11 = ebc.K(ap9.class);
                                        K11.H = ml0Var3;
                                        K11.I = rk9Var;
                                        K11.s = z2;
                                        arrayList.add(K11);
                                        arrayList4.add(ml0Var3);
                                        ml0Var2 = ml0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                rk9 rk9Var2 = hl9Var.v4;
                                int i252 = ap9.b;
                                ebc K112 = ebc.K(ap9.class);
                                K112.H = ml0Var3;
                                K112.I = rk9Var2;
                                K112.s = z2;
                                arrayList.add(K112);
                                arrayList4.add(ml0Var3);
                                ml0Var2 = ml0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(ml0Var3);
                        ml0Var2 = ml0Var3;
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
                nccVar.L();
            }
            if (ml0Var2 != null) {
                hl9Var.q3(ml0Var2, A4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                ml0 ml0Var4 = (ml0) arrayList4.get(i27);
                ml0Var4.n = false;
                ml0Var4.o = false;
                ml0Var4.l = 0;
                ml0Var4.m = 0;
                int size2 = ml0Var4.k.size();
                if (size2 != 0) {
                    ml0 ml0Var5 = i27 > 0 ? (ml0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    ml0 ml0Var6 = i28 < arrayList4.size() ? (ml0) arrayList4.get(i28) : null;
                    ml0Var4.l = size2 - o4(ml0Var4, ml0Var5);
                    int o4 = size2 - o4(ml0Var4, ml0Var6);
                    ml0Var4.m = o4;
                    ml0Var4.n = ml0Var4.l > 0 ? i26 : 0;
                    ml0Var4.o = o4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List P3(ml0 ml0Var) {
        if (ml0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (z3(ml0Var.b)) {
            ArrayList arrayList = ml0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        n27 n27Var = ml0Var.g;
        return n27Var != null ? Collections.singletonList(n27Var) : Collections.EMPTY_LIST;
    }

    public static void Q1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        ml0 ml0Var = new ml0(pageblockparagraph, i, i2);
        ml0Var.e = z;
        ml0Var.f = z2;
        arrayList.add(ml0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static vi9 Q3(View view) {
        if (view instanceof cp9) {
            return ((cp9) view).getEditText();
        }
        if (view instanceof bi9) {
            return ((bi9) view).getCaptionEditText();
        }
        if (view instanceof ji9) {
            return ((ji9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock R3(TL_iv.PageBlock pageBlock) {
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

    public static po9 S2(vi9 vi9Var) {
        for (ViewParent parent = vi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof po9) {
                return (po9) parent;
            }
        }
        return null;
    }

    public static n27 S3(lq6 lq6Var, String str) {
        n27 n27Var = new n27();
        n27Var.b = lq6Var.b;
        n27Var.e = str;
        n27Var.j = lq6Var.F;
        n27Var.k = lq6Var.G;
        String str2 = lq6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        n27Var.l = z ? 0 : lq6Var.J;
        n27Var.m = z ? 0 : lq6Var.K;
        n27Var.a = (byte) 1;
        n27Var.f = 0.0f;
        return n27Var;
    }

    public static boolean T4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(ep9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!amb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void U2(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    M2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new ml0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    U2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    ml0 ml0Var = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                    ml0Var.i = true;
                    arrayList.add(ml0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = ei9.a();
                    U2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((ml0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new ml0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout U4(po9 po9Var, boolean z) {
        so9 m;
        amb model = po9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : po9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (amb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = po9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return po9Var;
    }

    public static ArrayList V2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        U2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList e3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] g5(po9 po9Var) {
        amb ambVar = po9Var.G;
        for (int size = ambVar != null ? ambVar.g.size() : 0; size >= 0; size--) {
            vi9 n = po9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean j3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || B3(pageBlock);
    }

    public static boolean j4(vi9 vi9Var, float f, float f2) {
        if (vi9Var != null && vi9Var.getVisibility() == 0) {
            vi9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= vi9Var.getWidth() && f4 <= vi9Var.getHeight()) {
                int offsetForPosition = vi9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                vi9Var.P();
                vi9Var.setSelection(Math.max(0, Math.min(offsetForPosition, vi9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int n4(int i, ml0 ml0Var, boolean z) {
        if (ml0Var == null) {
            return hm.L(2.0f);
        }
        return mk9.y(16.0f, Math.max(0, i - (ml0Var.k.size() - (z ? ml0Var.l : ml0Var.m))), hm.L(2.0f));
    }

    public static int o4(ml0 ml0Var, ml0 ml0Var2) {
        ArrayList arrayList = ml0Var.k;
        int i = 0;
        if (ml0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = ml0Var2.k;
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
            if (childAt instanceof cp9) {
                ((cp9) childAt).setLocked(z);
            } else if (childAt instanceof po9) {
                ((po9) childAt).setLocked(z);
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).setLocked(z);
            } else if (childAt instanceof ni9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean t3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public static int u2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public static boolean v3(ml0 ml0Var) {
        return ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean x3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || C3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !cp9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean y3(TL_iv.PageBlock pageBlock) {
        return (C3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public static boolean z3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public final void A2() {
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = mm9.g(arrayList);
        E2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        U2(arrayList, mm9.b(g), hashMap);
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.onContentChanged();
            fl9Var.N();
        }
    }

    public final void A4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.f3.m(i);
            if (m instanceof cp9) {
                cp9 cp9Var = (cp9) m;
                vi9 authorEditText = (i2 == 1 && cp9Var.l()) ? cp9Var.getAuthorEditText() : cp9Var.getEditText();
                authorEditText.P();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof po9)) {
                if (m instanceof bi9) {
                    vi9 captionEditText = ((bi9) m).getCaptionEditText();
                    captionEditText.P();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            po9 po9Var = (po9) m;
            vi9 n = po9Var.n(i2);
            if (n == null) {
                n = po9Var.n(0);
            }
            if (n != null) {
                n.P();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final ml0 B2() {
        int i;
        ml0 C4;
        ml0 O2 = O2();
        if (O2 != null) {
            return O2;
        }
        vk9 vk9Var = this.v3;
        if (vk9Var == null || (i = vk9Var.p0) < 0 || (C4 = C4(i)) == null) {
            return null;
        }
        return C4;
    }

    public final void B4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof rh9) {
                rh9 rh9Var = (rh9) childAt;
                rh9Var.b.a(rh9Var.a, new y89((Object) rh9Var, (byte) 3));
            }
        }
        invalidate();
    }

    public final void C2() {
        ArrayList arrayList;
        vk9 vk9Var = this.v3;
        int i = vk9Var.p0;
        int i2 = vk9Var.r0;
        int i3 = vk9Var.s0;
        if (U1(i, i2, i3, vk9Var.u0, new String[]{""})) {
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
            ml0 ml0Var = (ml0) arrayList3.get(max);
            if (ml0Var.t == 0 && arrayList.indexOf(ml0Var) >= 0) {
                arrayList2.add(ml0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.u3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((ml0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        v2();
        U3();
        v4();
        vk9Var.e(false);
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        post(new bk9(this, (ml0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final ml0 C4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.x4;
        if (i < arrayList.size()) {
            return (ml0) arrayList.get(i);
        }
        return null;
    }

    public final boolean D2() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            vk9Var.e(false);
            return true;
        }
        if (this.q4 == null) {
            return false;
        }
        K2();
        return true;
    }

    public final void D4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new ml0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void E2() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null) {
            vk9Var.e(true);
        }
        K2();
        l3();
        IdentityHashMap identityHashMap = this.h4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((km9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((gm9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean E3() {
        int i;
        ml0 C4;
        vk9 vk9Var = this.v3;
        return vk9Var != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0 && i >= 0 && i < this.x4.size() && vk9Var.q0 == 1 && vk9Var.t0 == 1 && (C4 = C4(i)) != null && cp9.n(C4.b);
    }

    public final View E4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override // scc
    public final boolean F1() {
        return this.b4;
    }

    public final int F2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (v3((ml0) arrayList.get(i3))) {
                i2++;
            } else if (((ml0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean F3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    ml0 ml0Var = (ml0) arrayList.get(i);
                    if (!ml0Var.i && !v3(ml0Var)) {
                        if (!ml0Var.k.isEmpty() || cp9.n(ml0Var.b)) {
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

    public final int[] F4() {
        ArrayList arrayList = this.t3;
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w()) {
            ml0 O2 = O2();
            int indexOf = O2 != null ? arrayList.indexOf(O2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(C4(vk9Var.p0));
        int indexOf3 = arrayList.indexOf(C4(vk9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final vi9 G2(int i) {
        if (!v3(C4(i))) {
            return null;
        }
        View E4 = E4(i);
        if (E4 instanceof ji9) {
            return ((ji9) E4).getEditText();
        }
        return null;
    }

    public final boolean G3() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            int i = vk9Var.p0;
            int i2 = vk9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    ml0 C4 = C4(i);
                    if (C4 != null) {
                        if (A3(C4.b)) {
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

    public final boolean G4() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            if (J3()) {
                int i = vk9Var.p0;
                int i2 = vk9Var.q0;
                int i3 = vk9Var.t0;
                int i4 = vk9Var.r0;
                int i5 = vk9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    vi9 S4 = S4(i, i6);
                    if (S4 != null) {
                        int length = S4.length();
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
            } else if (w3()) {
                vi9 G2 = G2(vk9Var.p0);
                if (G2 != null && Math.max(0, Math.min(Math.min(vk9Var.r0, vk9Var.u0), G2.length())) < Math.max(0, Math.min(Math.max(vk9Var.r0, vk9Var.u0), G2.length()))) {
                    return true;
                }
            } else if (u3()) {
                vi9 q2 = q2(vk9Var.p0);
                if (q2 != null) {
                    int i9 = vk9Var.r0;
                    int i10 = vk9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), q2.length())) < Math.max(0, Math.min(Math.max(i9, i10), q2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean E3 = E3();
                int i11 = vk9Var.p0;
                if (E3) {
                    vi9 m4 = m4(i11);
                    if (m4 != null) {
                        int i12 = vk9Var.r0;
                        int i13 = vk9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), m4.length())) < Math.max(0, Math.min(Math.max(i12, i13), m4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = vk9Var.s0;
                    int i15 = vk9Var.r0;
                    int i16 = vk9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.x4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            ml0 C4 = C4(i17);
                            if (C4 != null) {
                                if (C4.t == 0) {
                                    TL_iv.PageBlock pageBlock = C4.b;
                                    if (!y3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int f2 = f2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, f2)) < Math.max(0, Math.min(i17 == i14 ? i16 : f2, f2))) {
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

    @Override // scc
    public final void H1() {
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int g;
        int A;
        int max;
        int max2;
        if (w3()) {
            vi9 G2 = G2(i2);
            return (G2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), G2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), G2.length()))) || (G2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!E3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                ml0 C4 = C4(i6);
                if (C4 != null) {
                    TL_iv.PageBlock pageBlock = C4.b;
                    if (y3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int f2 = f2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : f2;
                        int max3 = Math.max(0, Math.min(i7, f2));
                        int max4 = Math.max(0, Math.min(i8, f2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            cp9 s2 = s2(i6);
                            if (s2 != null ? (s2.getStyleDelegate().c(max3, max4) & i) != 0 : ep9.i(max3, max4, i, cp9.z(C4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        vi9 m4 = m4(i2);
        if (m4 == null || (g = mk9.g(i3, i5, (length = m4.length()), 0)) >= (A = ow6.A(i3, i5, length, 0)) || (m4.c(g, A) & i) == 0) {
        }
    }

    public final int[] H4() {
        vk9 vk9Var = this.v3;
        if (vk9Var == null) {
            return null;
        }
        int i = vk9Var.p0;
        int i2 = vk9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        ml0 C4 = C4(i);
        ml0 C42 = C4(i2);
        if (C4 == null || C42 == null) {
            return null;
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(C4);
        int indexOf2 = arrayList.indexOf(C42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // scc
    public final void I1() {
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.J();
        }
        B4();
    }

    public final boolean I3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            vi9 S4 = S4(i2, i7);
            if (S4 != null) {
                int length = S4.length();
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
                    if ((S4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void I4(vi9 vi9Var) {
        vi9Var.d2 = this.r3;
        vi9Var.D(new p82(this, (byte) 4));
    }

    @Override // scc
    public final void J1(xa9 xa9Var) {
        fl9 fl9Var = this.p3;
        if (fl9Var == null || xa9Var == null) {
            return;
        }
        View view = xa9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.b4 = fl9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean J3() {
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w()) {
            return false;
        }
        int i = vk9Var.p0;
        int i2 = vk9Var.s0;
        ml0 C4 = C4(i);
        return i == i2 && C4 != null && (C4.b instanceof TL_iv.pageBlockTable);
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
    public final void J4(po9 po9Var) {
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
        bw5 bw5Var;
        int i8;
        int L;
        int i9;
        int[] iArr;
        FrameLayout U4;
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
        final po9 po9Var2 = po9Var;
        final amb model = po9Var2.getModel();
        LinkedHashSet linkedHashSet = po9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = po9Var2.getSelectedCells();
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
                    int o = amb.o(pagetablecell);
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
                        if (amb.n(next) <= 1) {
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
                                                i6 = (z4 || !z2 || model.c >= ye7.t1(this.n3).m4.k0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                bw5Var = this.r4;
                                                i8 = i;
                                                if (bw5Var != null) {
                                                    this.r4 = null;
                                                    bw5Var.u();
                                                }
                                                L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout U42 = U4(po9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                U42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                                                    U4 = U42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    U4 = U4(po9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final bw5 L2 = this.p3.L(U4);
                                                L2.s = (short) 0;
                                                L2.t = false;
                                                L2.f0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(hm.L(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                te4.u(12.0f, 2131754018, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = brb.y6;
                                                wqb wqbVar = this.o3;
                                                asb.X(textView, i33, wqbVar);
                                                linearLayout.addView(textView, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, dve.r(-2, -2, 17));
                                                mj9 mj9Var = new mj9(R.drawable.iv_align_horiz_left, wqbVar, getContext());
                                                mj9Var.e = (byte) 4;
                                                mj9Var.updateColors();
                                                mj9Var.b();
                                                int i34 = brb.G8;
                                                mj9Var.c(i34);
                                                linearLayout2.addView(mj9Var, dve.o(32, 32));
                                                mj9 mj9Var2 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar, getContext());
                                                mj9Var2.e = (byte) 4;
                                                mj9Var2.updateColors();
                                                mj9Var2.b();
                                                mj9Var2.c(i34);
                                                linearLayout2.addView(mj9Var2, dve.o(32, 32));
                                                mj9 mj9Var3 = new mj9(R.drawable.iv_align_horiz_right, wqbVar, getContext());
                                                mj9Var3.e = (byte) 4;
                                                mj9Var3.updateColors();
                                                mj9Var3.b();
                                                mj9Var3.c(i34);
                                                final mj9[] mj9VarArr = {mj9Var, mj9Var2, mj9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(mj9Var3, dve.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), dve.o(8, 0));
                                                mj9 mj9Var4 = new mj9(R.drawable.iv_align_vert_top, wqbVar, getContext());
                                                mj9Var4.e = (byte) 4;
                                                mj9Var4.updateColors();
                                                mj9Var4.b();
                                                mj9Var4.c(i34);
                                                linearLayout2.addView(mj9Var4, dve.o(32, 32));
                                                mj9 mj9Var5 = new mj9(R.drawable.iv_align_vert_middle, wqbVar, getContext());
                                                mj9Var5.e = (byte) 4;
                                                mj9Var5.updateColors();
                                                mj9Var5.b();
                                                mj9Var5.c(i34);
                                                linearLayout2.addView(mj9Var5, dve.o(32, 32));
                                                mj9 mj9Var6 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar, getContext());
                                                mj9Var6.e = (byte) 4;
                                                mj9Var6.updateColors();
                                                mj9Var6.b();
                                                mj9Var6.c(i34);
                                                final mj9[] mj9VarArr2 = {mj9Var4, mj9Var5, mj9Var6};
                                                linearLayout2.addView(mj9Var6, dve.o(32, 32));
                                                L2.p(linearLayout);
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
                                                    mj9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    mj9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    mj9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: yj9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            mj9[] mj9VarArr3 = mj9VarArr;
                                                            int i37 = i16;
                                                            po9 po9Var3 = po9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    ro9 ro9Var = po9Var3.w;
                                                                    Iterator it9 = po9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        amb.k(pagetablecell4, i37);
                                                                        so9 m = ro9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ro9Var.invalidate();
                                                                    pk9 pk9Var = po9Var3.F;
                                                                    if (pk9Var != null && po9Var3.a != null) {
                                                                        pk9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        mj9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ro9 ro9Var2 = po9Var3.w;
                                                                    Iterator it10 = po9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        amb.m(pagetablecell5, i37);
                                                                        so9 m2 = ro9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ro9Var2.invalidate();
                                                                    pk9 pk9Var2 = po9Var3.F;
                                                                    if (pk9Var2 != null && po9Var3.a != null) {
                                                                        pk9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        mj9VarArr3[i39].setSelected(i39 == i37);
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
                                                    mj9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: yj9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            mj9[] mj9VarArr3 = mj9VarArr2;
                                                            int i37 = i17;
                                                            po9 po9Var3 = po9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    ro9 ro9Var = po9Var3.w;
                                                                    Iterator it9 = po9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        amb.k(pagetablecell4, i37);
                                                                        so9 m = ro9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ro9Var.invalidate();
                                                                    pk9 pk9Var = po9Var3.F;
                                                                    if (pk9Var != null && po9Var3.a != null) {
                                                                        pk9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        mj9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ro9 ro9Var2 = po9Var3.w;
                                                                    Iterator it10 = po9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        amb.m(pagetablecell5, i37);
                                                                        so9 m2 = ro9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ro9Var2.invalidate();
                                                                    pk9 pk9Var2 = po9Var3.F;
                                                                    if (pk9Var2 != null && po9Var3.a != null) {
                                                                        pk9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        mj9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                L2.n(true);
                                                L2.Y = op7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = nd6.M0(2131753956, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = nd6.M0(2131753984, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131753983;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131753982 : 2131753985;
                                                        }
                                                        M0 = nd6.M0(i18, str);
                                                    }
                                                    L2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        L2.b(R.drawable.iv_table_merge, nd6.M0(2131753961, null), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = ambVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        L2.b(R.drawable.iv_table_unmerge, nd6.M0(2131753953, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        L2.b(R.drawable.iv_table_insert_left, nd6.M0(2131753971, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        L2.b(R.drawable.iv_table_insert_right, nd6.M0(2131753970, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        L2.b(R.drawable.iv_table_insert_top, nd6.M0(2131753973, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        L2.b(R.drawable.iv_table_insert_bottom, nd6.M0(2131753972, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b10, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = nd6.M0(2131754000, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b102, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        L2.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        L2.b(R.drawable.iv_table_remove, nd6.M0(2131753996, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b102, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        L2.b(R.drawable.iv_table_remove, nd6.M0(2131753995, str2), new Runnable(this) { // from class: zj9
                                                            public final /* synthetic */ hl9 b;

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
                                                                hl9 hl9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                po9 po9Var3 = po9Var2;
                                                                hl9 hl9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = po9Var3.I;
                                                                        if (po9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            hl9Var = hl9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = po9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            amb ambVar = po9Var3.G;
                                                                            ambVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                hl9Var = hl9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[ambVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < ambVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[ambVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < ambVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    ambVar.a.rows.clear();
                                                                                    ambVar.i();
                                                                                    hl9Var = hl9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = ambVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = ambVar.b(pagetablecell4);
                                                                                        int a2 = ambVar.a(pagetablecell4);
                                                                                        int o2 = amb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        hl9 hl9Var3 = hl9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < ambVar.b; i44++) {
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
                                                                                        hl9Var2 = hl9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    hl9Var = hl9Var2;
                                                                                    ambVar.j(identityHashMap, i38);
                                                                                    ambVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z10) {
                                                                                po9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        hl9Var.K2();
                                                                        break;
                                                                    case 1:
                                                                        ml0 row = po9Var3.getRow();
                                                                        hl9Var2.K2();
                                                                        if (row != null) {
                                                                            uj9 uj9Var = hl9Var2.R3;
                                                                            if (uj9Var != null) {
                                                                                uj9Var.d();
                                                                            }
                                                                            hl9Var2.u4(row);
                                                                            uj9 uj9Var2 = hl9Var2.R3;
                                                                            if (uj9Var2 != null) {
                                                                                uj9Var2.h();
                                                                            }
                                                                            fl9 fl9Var = hl9Var2.p3;
                                                                            if (fl9Var != null) {
                                                                                fl9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = po9Var3.I;
                                                                        if (po9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, po9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, po9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                amb ambVar2 = po9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = ambVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = ambVar2.a(pagetablecell6);
                                                                                        int o3 = amb.o(pagetablecell6);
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
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < ambVar2.b && i53 < ambVar2.c) {
                                                                                                    hashSet9.add(ambVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new j01(ambVar2, (byte) 10));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = amb.g((TL_iv.pageTableCell) obj2);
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
                                                                                            TL_iv.pageTableCell pagetablecell7 = ambVar2.d[i47][i48];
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
                                                                                            amb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = ambVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            ambVar2.i();
                                                                                            po9Var3.x();
                                                                                            po9Var3.w.invalidate();
                                                                                            po9Var3.s(i45, i46);
                                                                                            po9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = po9Var3.I;
                                                                        if (po9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (amb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = po9Var3.G.b(pagetablecell9);
                                                                            int a4 = po9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (po9Var3.G.p(pagetablecell9)) {
                                                                                po9Var3.x();
                                                                                po9Var3.w.invalidate();
                                                                                po9Var3.s(b102, a4);
                                                                                po9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 4:
                                                                        po9Var3.i(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 5:
                                                                        po9Var3.i(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 6:
                                                                        po9Var3.j(true);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    case 7:
                                                                        po9Var3.j(false);
                                                                        hl9Var2.K2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = po9Var3.I;
                                                                        if (po9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = po9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            amb ambVar3 = po9Var3.G;
                                                                            ambVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[ambVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < ambVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[ambVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < ambVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    ambVar3.a.rows.clear();
                                                                                    ambVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = ambVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = ambVar3.b(pagetablecell10);
                                                                                        int a6 = ambVar3.a(pagetablecell10);
                                                                                        int o4 = amb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < ambVar3.c; i67++) {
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
                                                                                    ambVar3.j(identityHashMap2, ambVar3.b);
                                                                                    ambVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            po9Var3.x();
                                                                            if (z11) {
                                                                                po9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        hl9Var2.K2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        L2.n(r9);
                                                        final byte b12 = 0;
                                                        L2.h(new Runnable() { // from class: ak9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                a8[] a8VarArr = r4;
                                                                po9 po9Var3 = po9Var2;
                                                                amb ambVar = model;
                                                                bw5 bw5Var2 = L2;
                                                                switch (b13) {
                                                                    case 0:
                                                                        bw5Var2.t0 = true;
                                                                        boolean z10 = !ambVar.a.bordered;
                                                                        amb ambVar2 = po9Var3.G;
                                                                        if (ambVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                po9Var3.w.invalidate();
                                                                                pk9 pk9Var = po9Var3.F;
                                                                                if (pk9Var != null && po9Var3.a != null) {
                                                                                    pk9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        bw5Var2.t0 = true;
                                                                        boolean z11 = !ambVar.a.compact;
                                                                        amb ambVar3 = po9Var3.G;
                                                                        if (ambVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = ambVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ro9 ro9Var = po9Var3.w;
                                                                                if (ro9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ro9Var.getChildCount(); i37++) {
                                                                                        View childAt = ro9Var.getChildAt(i37);
                                                                                        if (childAt instanceof so9) {
                                                                                            ((so9) childAt).setCompact(ro9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ro9Var.requestLayout();
                                                                                    ro9Var.invalidate();
                                                                                }
                                                                                po9Var3.x.requestLayout();
                                                                                po9Var3.requestLayout();
                                                                                pk9 pk9Var2 = po9Var3.F;
                                                                                if (pk9Var2 != null && po9Var3.a != null) {
                                                                                    pk9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, nd6.M0(2131753952, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        po9Var2 = po9Var;
                                                        L2.h(new Runnable() { // from class: ak9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                a8[] a8VarArr = r4;
                                                                po9 po9Var3 = po9Var2;
                                                                amb ambVar = model;
                                                                bw5 bw5Var2 = L2;
                                                                switch (b132) {
                                                                    case 0:
                                                                        bw5Var2.t0 = true;
                                                                        boolean z10 = !ambVar.a.bordered;
                                                                        amb ambVar2 = po9Var3.G;
                                                                        if (ambVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = ambVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                po9Var3.w.invalidate();
                                                                                pk9 pk9Var = po9Var3.F;
                                                                                if (pk9Var != null && po9Var3.a != null) {
                                                                                    pk9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        bw5Var2.t0 = true;
                                                                        boolean z11 = !ambVar.a.compact;
                                                                        amb ambVar3 = po9Var3.G;
                                                                        if (ambVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = ambVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ro9 ro9Var = po9Var3.w;
                                                                                if (ro9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ro9Var.getChildCount(); i37++) {
                                                                                        View childAt = ro9Var.getChildAt(i37);
                                                                                        if (childAt instanceof so9) {
                                                                                            ((so9) childAt).setCompact(ro9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ro9Var.requestLayout();
                                                                                    ro9Var.invalidate();
                                                                                }
                                                                                po9Var3.x.requestLayout();
                                                                                po9Var3.requestLayout();
                                                                                pk9 pk9Var2 = po9Var3.F;
                                                                                if (pk9Var2 != null && po9Var3.a != null) {
                                                                                    pk9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, nd6.M0(2131753951, str2), pageblocktable.compact);
                                                        final a8[] a8VarArr = {L2.z(), L2.z()};
                                                    }
                                                    L2.p = new bd8(this, L2, po9Var2, (byte) 20);
                                                    this.r4 = L2;
                                                    L2.a0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                L2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                                                L2.p = new bd8(this, L2, po9Var2, (byte) 20);
                                                this.r4 = L2;
                                                L2.a0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        bw5Var = this.r4;
                                        i8 = i;
                                        if (bw5Var != null) {
                                        }
                                        L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout U422 = U4(po9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        U422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                                        }
                                        final bw5 L22 = this.p3.L(U4);
                                        L22.s = (short) 0;
                                        L22.t = false;
                                        L22.f0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(hm.L(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        te4.u(12.0f, 2131754018, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = brb.y6;
                                        wqb wqbVar2 = this.o3;
                                        asb.X(textView2, i332, wqbVar2);
                                        linearLayout3.addView(textView2, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, dve.r(-2, -2, 17));
                                        mj9 mj9Var7 = new mj9(R.drawable.iv_align_horiz_left, wqbVar2, getContext());
                                        mj9Var7.e = (byte) 4;
                                        mj9Var7.updateColors();
                                        mj9Var7.b();
                                        int i342 = brb.G8;
                                        mj9Var7.c(i342);
                                        linearLayout22.addView(mj9Var7, dve.o(32, 32));
                                        mj9 mj9Var22 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar2, getContext());
                                        mj9Var22.e = (byte) 4;
                                        mj9Var22.updateColors();
                                        mj9Var22.b();
                                        mj9Var22.c(i342);
                                        linearLayout22.addView(mj9Var22, dve.o(32, 32));
                                        mj9 mj9Var32 = new mj9(R.drawable.iv_align_horiz_right, wqbVar2, getContext());
                                        mj9Var32.e = (byte) 4;
                                        mj9Var32.updateColors();
                                        mj9Var32.b();
                                        mj9Var32.c(i342);
                                        final mj9[] mj9VarArr3 = {mj9Var7, mj9Var22, mj9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(mj9Var32, dve.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), dve.o(8, 0));
                                        mj9 mj9Var42 = new mj9(R.drawable.iv_align_vert_top, wqbVar2, getContext());
                                        mj9Var42.e = (byte) 4;
                                        mj9Var42.updateColors();
                                        mj9Var42.b();
                                        mj9Var42.c(i342);
                                        linearLayout22.addView(mj9Var42, dve.o(32, 32));
                                        mj9 mj9Var52 = new mj9(R.drawable.iv_align_vert_middle, wqbVar2, getContext());
                                        mj9Var52.e = (byte) 4;
                                        mj9Var52.updateColors();
                                        mj9Var52.b();
                                        mj9Var52.c(i342);
                                        linearLayout22.addView(mj9Var52, dve.o(32, 32));
                                        mj9 mj9Var62 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar2, getContext());
                                        mj9Var62.e = (byte) 4;
                                        mj9Var62.updateColors();
                                        mj9Var62.b();
                                        mj9Var62.c(i342);
                                        final mj9[] mj9VarArr22 = {mj9Var42, mj9Var52, mj9Var62};
                                        linearLayout22.addView(mj9Var62, dve.o(32, 32));
                                        L22.p(linearLayout3);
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
                                        L22.n(true);
                                        L22.Y = op7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        L22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                                        L22.p = new bd8(this, L22, po9Var2, (byte) 20);
                                        this.r4 = L22;
                                        L22.a0();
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
                                bw5Var = this.r4;
                                i8 = i;
                                if (bw5Var != null) {
                                }
                                L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout U4222 = U4(po9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                U4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                                }
                                final bw5 L222 = this.p3.L(U4);
                                L222.s = (short) 0;
                                L222.t = false;
                                L222.f0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(hm.L(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                te4.u(12.0f, 2131754018, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = brb.y6;
                                wqb wqbVar22 = this.o3;
                                asb.X(textView22, i3322, wqbVar22);
                                linearLayout32.addView(textView22, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, dve.r(-2, -2, 17));
                                mj9 mj9Var72 = new mj9(R.drawable.iv_align_horiz_left, wqbVar22, getContext());
                                mj9Var72.e = (byte) 4;
                                mj9Var72.updateColors();
                                mj9Var72.b();
                                int i3422 = brb.G8;
                                mj9Var72.c(i3422);
                                linearLayout222.addView(mj9Var72, dve.o(32, 32));
                                mj9 mj9Var222 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar22, getContext());
                                mj9Var222.e = (byte) 4;
                                mj9Var222.updateColors();
                                mj9Var222.b();
                                mj9Var222.c(i3422);
                                linearLayout222.addView(mj9Var222, dve.o(32, 32));
                                mj9 mj9Var322 = new mj9(R.drawable.iv_align_horiz_right, wqbVar22, getContext());
                                mj9Var322.e = (byte) 4;
                                mj9Var322.updateColors();
                                mj9Var322.b();
                                mj9Var322.c(i3422);
                                final mj9[] mj9VarArr32 = {mj9Var72, mj9Var222, mj9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(mj9Var322, dve.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), dve.o(8, 0));
                                mj9 mj9Var422 = new mj9(R.drawable.iv_align_vert_top, wqbVar22, getContext());
                                mj9Var422.e = (byte) 4;
                                mj9Var422.updateColors();
                                mj9Var422.b();
                                mj9Var422.c(i3422);
                                linearLayout222.addView(mj9Var422, dve.o(32, 32));
                                mj9 mj9Var522 = new mj9(R.drawable.iv_align_vert_middle, wqbVar22, getContext());
                                mj9Var522.e = (byte) 4;
                                mj9Var522.updateColors();
                                mj9Var522.b();
                                mj9Var522.c(i3422);
                                linearLayout222.addView(mj9Var522, dve.o(32, 32));
                                mj9 mj9Var622 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar22, getContext());
                                mj9Var622.e = (byte) 4;
                                mj9Var622.updateColors();
                                mj9Var622.b();
                                mj9Var622.c(i3422);
                                final mj9[] mj9VarArr222 = {mj9Var422, mj9Var522, mj9Var622};
                                linearLayout222.addView(mj9Var622, dve.o(32, 32));
                                L222.p(linearLayout32);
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
                                L222.n(true);
                                L222.Y = op7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                L222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                                L222.p = new bd8(this, L222, po9Var2, (byte) 20);
                                this.r4 = L222;
                                L222.a0();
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
                            bw5Var = this.r4;
                            i8 = i;
                            if (bw5Var != null) {
                            }
                            L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout U42222 = U4(po9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            U42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                            }
                            final bw5 L2222 = this.p3.L(U4);
                            L2222.s = (short) 0;
                            L2222.t = false;
                            L2222.f0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(hm.L(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            te4.u(12.0f, 2131754018, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = brb.y6;
                            wqb wqbVar222 = this.o3;
                            asb.X(textView222, i33222, wqbVar222);
                            linearLayout322.addView(textView222, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, dve.r(-2, -2, 17));
                            mj9 mj9Var722 = new mj9(R.drawable.iv_align_horiz_left, wqbVar222, getContext());
                            mj9Var722.e = (byte) 4;
                            mj9Var722.updateColors();
                            mj9Var722.b();
                            int i34222 = brb.G8;
                            mj9Var722.c(i34222);
                            linearLayout2222.addView(mj9Var722, dve.o(32, 32));
                            mj9 mj9Var2222 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar222, getContext());
                            mj9Var2222.e = (byte) 4;
                            mj9Var2222.updateColors();
                            mj9Var2222.b();
                            mj9Var2222.c(i34222);
                            linearLayout2222.addView(mj9Var2222, dve.o(32, 32));
                            mj9 mj9Var3222 = new mj9(R.drawable.iv_align_horiz_right, wqbVar222, getContext());
                            mj9Var3222.e = (byte) 4;
                            mj9Var3222.updateColors();
                            mj9Var3222.b();
                            mj9Var3222.c(i34222);
                            final mj9[] mj9VarArr322 = {mj9Var722, mj9Var2222, mj9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(mj9Var3222, dve.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), dve.o(8, 0));
                            mj9 mj9Var4222 = new mj9(R.drawable.iv_align_vert_top, wqbVar222, getContext());
                            mj9Var4222.e = (byte) 4;
                            mj9Var4222.updateColors();
                            mj9Var4222.b();
                            mj9Var4222.c(i34222);
                            linearLayout2222.addView(mj9Var4222, dve.o(32, 32));
                            mj9 mj9Var5222 = new mj9(R.drawable.iv_align_vert_middle, wqbVar222, getContext());
                            mj9Var5222.e = (byte) 4;
                            mj9Var5222.updateColors();
                            mj9Var5222.b();
                            mj9Var5222.c(i34222);
                            linearLayout2222.addView(mj9Var5222, dve.o(32, 32));
                            mj9 mj9Var6222 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar222, getContext());
                            mj9Var6222.e = (byte) 4;
                            mj9Var6222.updateColors();
                            mj9Var6222.b();
                            mj9Var6222.c(i34222);
                            final mj9[] mj9VarArr2222 = {mj9Var4222, mj9Var5222, mj9Var6222};
                            linearLayout2222.addView(mj9Var6222, dve.o(32, 32));
                            L2222.p(linearLayout322);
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
                            L2222.n(true);
                            L2222.Y = op7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            L2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                            L2222.p = new bd8(this, L2222, po9Var2, (byte) 20);
                            this.r4 = L2222;
                            L2222.a0();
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
                        bw5Var = this.r4;
                        i8 = i;
                        if (bw5Var != null) {
                        }
                        L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout U422222 = U4(po9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        U422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                        }
                        final bw5 L22222 = this.p3.L(U4);
                        L22222.s = (short) 0;
                        L22222.t = false;
                        L22222.f0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(hm.L(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        te4.u(12.0f, 2131754018, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = brb.y6;
                        wqb wqbVar2222 = this.o3;
                        asb.X(textView2222, i332222, wqbVar2222);
                        linearLayout3222.addView(textView2222, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, dve.r(-2, -2, 17));
                        mj9 mj9Var7222 = new mj9(R.drawable.iv_align_horiz_left, wqbVar2222, getContext());
                        mj9Var7222.e = (byte) 4;
                        mj9Var7222.updateColors();
                        mj9Var7222.b();
                        int i342222 = brb.G8;
                        mj9Var7222.c(i342222);
                        linearLayout22222.addView(mj9Var7222, dve.o(32, 32));
                        mj9 mj9Var22222 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar2222, getContext());
                        mj9Var22222.e = (byte) 4;
                        mj9Var22222.updateColors();
                        mj9Var22222.b();
                        mj9Var22222.c(i342222);
                        linearLayout22222.addView(mj9Var22222, dve.o(32, 32));
                        mj9 mj9Var32222 = new mj9(R.drawable.iv_align_horiz_right, wqbVar2222, getContext());
                        mj9Var32222.e = (byte) 4;
                        mj9Var32222.updateColors();
                        mj9Var32222.b();
                        mj9Var32222.c(i342222);
                        final mj9[] mj9VarArr3222 = {mj9Var7222, mj9Var22222, mj9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(mj9Var32222, dve.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), dve.o(8, 0));
                        mj9 mj9Var42222 = new mj9(R.drawable.iv_align_vert_top, wqbVar2222, getContext());
                        mj9Var42222.e = (byte) 4;
                        mj9Var42222.updateColors();
                        mj9Var42222.b();
                        mj9Var42222.c(i342222);
                        linearLayout22222.addView(mj9Var42222, dve.o(32, 32));
                        mj9 mj9Var52222 = new mj9(R.drawable.iv_align_vert_middle, wqbVar2222, getContext());
                        mj9Var52222.e = (byte) 4;
                        mj9Var52222.updateColors();
                        mj9Var52222.b();
                        mj9Var52222.c(i342222);
                        linearLayout22222.addView(mj9Var52222, dve.o(32, 32));
                        mj9 mj9Var62222 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar2222, getContext());
                        mj9Var62222.e = (byte) 4;
                        mj9Var62222.updateColors();
                        mj9Var62222.b();
                        mj9Var62222.c(i342222);
                        final mj9[] mj9VarArr22222 = {mj9Var42222, mj9Var52222, mj9Var62222};
                        linearLayout22222.addView(mj9Var62222, dve.o(32, 32));
                        L22222.p(linearLayout3222);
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
                        L22222.n(true);
                        L22222.Y = op7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        L22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                        L22222.p = new bd8(this, L22222, po9Var2, (byte) 20);
                        this.r4 = L22222;
                        L22222.a0();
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
                    bw5Var = this.r4;
                    i8 = i;
                    if (bw5Var != null) {
                    }
                    L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout U4222222 = U4(po9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    U4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
                    }
                    final bw5 L222222 = this.p3.L(U4);
                    L222222.s = (short) 0;
                    L222222.t = false;
                    L222222.f0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(hm.L(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    te4.u(12.0f, 2131754018, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = brb.y6;
                    wqb wqbVar22222 = this.o3;
                    asb.X(textView22222, i3322222, wqbVar22222);
                    linearLayout32222.addView(textView22222, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, dve.r(-2, -2, 17));
                    mj9 mj9Var72222 = new mj9(R.drawable.iv_align_horiz_left, wqbVar22222, getContext());
                    mj9Var72222.e = (byte) 4;
                    mj9Var72222.updateColors();
                    mj9Var72222.b();
                    int i3422222 = brb.G8;
                    mj9Var72222.c(i3422222);
                    linearLayout222222.addView(mj9Var72222, dve.o(32, 32));
                    mj9 mj9Var222222 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar22222, getContext());
                    mj9Var222222.e = (byte) 4;
                    mj9Var222222.updateColors();
                    mj9Var222222.b();
                    mj9Var222222.c(i3422222);
                    linearLayout222222.addView(mj9Var222222, dve.o(32, 32));
                    mj9 mj9Var322222 = new mj9(R.drawable.iv_align_horiz_right, wqbVar22222, getContext());
                    mj9Var322222.e = (byte) 4;
                    mj9Var322222.updateColors();
                    mj9Var322222.b();
                    mj9Var322222.c(i3422222);
                    final mj9[] mj9VarArr32222 = {mj9Var72222, mj9Var222222, mj9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(mj9Var322222, dve.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), dve.o(8, 0));
                    mj9 mj9Var422222 = new mj9(R.drawable.iv_align_vert_top, wqbVar22222, getContext());
                    mj9Var422222.e = (byte) 4;
                    mj9Var422222.updateColors();
                    mj9Var422222.b();
                    mj9Var422222.c(i3422222);
                    linearLayout222222.addView(mj9Var422222, dve.o(32, 32));
                    mj9 mj9Var522222 = new mj9(R.drawable.iv_align_vert_middle, wqbVar22222, getContext());
                    mj9Var522222.e = (byte) 4;
                    mj9Var522222.updateColors();
                    mj9Var522222.b();
                    mj9Var522222.c(i3422222);
                    linearLayout222222.addView(mj9Var522222, dve.o(32, 32));
                    mj9 mj9Var622222 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar22222, getContext());
                    mj9Var622222.e = (byte) 4;
                    mj9Var622222.updateColors();
                    mj9Var622222.b();
                    mj9Var622222.c(i3422222);
                    final mj9[] mj9VarArr222222 = {mj9Var422222, mj9Var522222, mj9Var622222};
                    linearLayout222222.addView(mj9Var622222, dve.o(32, 32));
                    L222222.p(linearLayout32222);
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
                    L222222.n(true);
                    L222222.Y = op7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    L222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
                    L222222.p = new bd8(this, L222222, po9Var2, (byte) 20);
                    this.r4 = L222222;
                    L222222.a0();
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
            bw5Var = this.r4;
            i8 = i;
            if (bw5Var != null) {
            }
            L = hm.L(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout U42222222 = U4(po9Var2, false);
            i9 = i5;
            iArr = new int[2];
            U42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - L) - hm.L(8.0f) >= hm.L(8.0f) + hm.m) {
            }
            final bw5 L2222222 = this.p3.L(U4);
            L2222222.s = (short) 0;
            L2222222.t = false;
            L2222222.f0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(hm.L(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            te4.u(12.0f, 2131754018, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = brb.y6;
            wqb wqbVar222222 = this.o3;
            asb.X(textView222222, i33222222, wqbVar222222);
            linearLayout322222.addView(textView222222, dve.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, dve.r(-2, -2, 17));
            mj9 mj9Var722222 = new mj9(R.drawable.iv_align_horiz_left, wqbVar222222, getContext());
            mj9Var722222.e = (byte) 4;
            mj9Var722222.updateColors();
            mj9Var722222.b();
            int i34222222 = brb.G8;
            mj9Var722222.c(i34222222);
            linearLayout2222222.addView(mj9Var722222, dve.o(32, 32));
            mj9 mj9Var2222222 = new mj9(R.drawable.iv_align_horiz_middle, wqbVar222222, getContext());
            mj9Var2222222.e = (byte) 4;
            mj9Var2222222.updateColors();
            mj9Var2222222.b();
            mj9Var2222222.c(i34222222);
            linearLayout2222222.addView(mj9Var2222222, dve.o(32, 32));
            mj9 mj9Var3222222 = new mj9(R.drawable.iv_align_horiz_right, wqbVar222222, getContext());
            mj9Var3222222.e = (byte) 4;
            mj9Var3222222.updateColors();
            mj9Var3222222.b();
            mj9Var3222222.c(i34222222);
            final mj9[] mj9VarArr322222 = {mj9Var722222, mj9Var2222222, mj9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(mj9Var3222222, dve.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), dve.o(8, 0));
            mj9 mj9Var4222222 = new mj9(R.drawable.iv_align_vert_top, wqbVar222222, getContext());
            mj9Var4222222.e = (byte) 4;
            mj9Var4222222.updateColors();
            mj9Var4222222.b();
            mj9Var4222222.c(i34222222);
            linearLayout2222222.addView(mj9Var4222222, dve.o(32, 32));
            mj9 mj9Var5222222 = new mj9(R.drawable.iv_align_vert_middle, wqbVar222222, getContext());
            mj9Var5222222.e = (byte) 4;
            mj9Var5222222.updateColors();
            mj9Var5222222.b();
            mj9Var5222222.c(i34222222);
            linearLayout2222222.addView(mj9Var5222222, dve.o(32, 32));
            mj9 mj9Var6222222 = new mj9(R.drawable.iv_align_vert_bottom, wqbVar222222, getContext());
            mj9Var6222222.e = (byte) 4;
            mj9Var6222222.updateColors();
            mj9Var6222222.b();
            mj9Var6222222.c(i34222222);
            final mj9[] mj9VarArr2222222 = {mj9Var4222222, mj9Var5222222, mj9Var6222222};
            linearLayout2222222.addView(mj9Var6222222, dve.o(32, 32));
            L2222222.p(linearLayout322222);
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
            L2222222.n(true);
            L2222222.Y = op7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            L2222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new tt6((Object) this, (Object) po9Var2, z6, (byte) 17), false);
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
            L2222222.p = new bd8(this, L2222222, po9Var2, (byte) 20);
            this.r4 = L2222222;
            L2222222.a0();
        }
    }

    @Override // scc
    public final void K1(xa9 xa9Var) {
        ml0 ml0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (ml0Var == null) {
            if (xa9Var != null) {
                View view = xa9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        u4(ml0Var);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.onContentChanged();
        }
    }

    public final void K2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        bw5 bw5Var = this.r4;
        if (bw5Var != null) {
            this.r4 = null;
            bw5Var.u();
        }
        po9 po9Var = this.q4;
        if (po9Var != null) {
            LinkedHashSet linkedHashSet = po9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                po9Var.w.invalidate();
                po9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean K3() {
        gs gsVar = ye7.t1(this.n3).m4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += P3((ml0) arrayList.get(i)).size();
            i++;
        }
        ArrayList X2 = X2();
        vj9 vj9Var = new vj9();
        vj9Var.d = i2;
        vj9Var.b = X2.size() + vj9Var.b;
        for (int i3 = 0; i3 < X2.size(); i3++) {
            vj9.b((TL_iv.PageBlock) X2.get(i3), 1, vj9Var);
        }
        return vj9Var.a <= gsVar.g0.f() && vj9Var.b <= gsVar.h0.f() && vj9Var.c <= gsVar.i0.f() && vj9Var.d <= gsVar.j0.f() && vj9Var.e <= gsVar.k0.f();
    }

    public final cp9 K4() {
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w()) {
            return null;
        }
        int i = vk9Var.p0;
        int i2 = vk9Var.s0;
        ml0 C4 = C4(i);
        if (i == i2 && C4 != null && y3(C4.b)) {
            return s2(i);
        }
        return null;
    }

    @Override // scc
    public final void L1(xa9 xa9Var) {
        int b;
        ebc G;
        ml0 ml0Var = null;
        if (xa9Var != null && (b = xa9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof ml0) {
                ml0Var = (ml0) obj;
            }
        }
        this.a4 = ml0Var;
        this.b4 = false;
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.i();
        }
    }

    public final Editable L4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (v3(C4(i))) {
            vi9 G2 = G2(i);
            if (G2 != null) {
                return G2.getText();
            }
            return null;
        }
        if (E3()) {
            vi9 m4 = m4(i);
            if (m4 != null) {
                return m4.getText();
            }
            return null;
        }
        ml0 C4 = C4(i);
        if (C4 == null || !y3(C4.b)) {
            return null;
        }
        int f2 = f2(i);
        if (mk9.g(i2, i4, f2, 0) >= ow6.A(i2, i4, f2, 0)) {
            return null;
        }
        cp9 s2 = s2(i);
        return s2 != null ? s2.getEditText().getText() : cp9.z(C4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock M4(ml0 ml0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!y3(ml0Var.b)) {
            return null;
        }
        Editable R4 = R4(ml0Var);
        int length = R4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(R4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (pageBlock != null) {
            try {
                J2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        cp9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final vi9 N2() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return (vi9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                return ((cp9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] N3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, cp9.y(((ml0) this.V3.get(size2)).b).length()};
            }
            int length = cp9.y(((ml0) arrayList.get(i2)).b).length();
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
    public final boolean N4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        ml0 ml0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        uj9 uj9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        uj9 uj9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.t3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        ml0 ml0Var2 = (ml0) arrayList3.get(i5);
                        if (!ml0Var2.i && !v3(ml0Var2) && !C3(ml0Var2.b) && !j3(ml0Var2.b) && !(ml0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    ml0Var = (ml0) arrayList3.get(i);
                    ml0 ml0Var3 = (ml0) arrayList3.get(i2);
                    z = cp9.z(ml0Var.b);
                    z2 = i != i2 ? z : cp9.z(ml0Var3.b);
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
                    uj9Var = this.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !D3((ml0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock R3 = R3(ml0Var.b);
                            cp9.b(R3, subSequence);
                            arrayList2.add(0, new ml0(R3, ml0Var.c, ml0Var.d));
                        }
                        ml0Var = (ml0) b10.g(1, arrayList);
                        if (ml0Var != null) {
                            boolean v3 = v3(ml0Var);
                            TL_iv.PageBlock pageBlock = ml0Var.b;
                            if (v3) {
                                i6 = ep9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || A3(pageBlock)) && (z3 = cp9.z(ml0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock R32 = R3(ml0Var3.b);
                                cp9.b(R32, subSequence2);
                                arrayList2.add(new ml0(R32, ml0Var3.c, ml0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (ml0) arrayList2.get(i7));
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
                        CharSequence z4 = cp9.z(((ml0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        cp9.b(ml0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    v4();
                    this.v3.e(false);
                    this.g3.O(false);
                    uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    post(new dk9(this, ml0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                ml0Var = (ml0) arrayList3.get(i);
                ml0 ml0Var32 = (ml0) arrayList3.get(i2);
                z = cp9.z(ml0Var.b);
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
                uj9Var = this.R3;
                if (uj9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                ml0Var = (ml0) b10.g(1, arrayList);
                if (ml0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                v4();
                this.v3.e(false);
                this.g3.O(false);
                uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                }
                post(new dk9(this, ml0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean O1(ml0 ml0Var, ml0 ml0Var2, int i) {
        if (y3(ml0Var.b)) {
            TL_iv.PageBlock pageBlock = ml0Var2.b;
            ArrayList arrayList = ml0Var2.k;
            if (y3(pageBlock)) {
                View E1 = E1(ml0Var2);
                if (E1 instanceof cp9) {
                    vi9 editText = ((cp9) E1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = uw3.n(cp9.z(ml0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, A3(ml0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        cp9.b(ml0Var.b, editText.getText());
                        ml0Var2.b = ml0Var.b;
                        ml0Var2.c = ml0Var.c;
                        ml0Var2.d = ml0Var.d;
                        ml0Var2.e = ml0Var.e;
                        ml0Var2.f = ml0Var.f;
                        arrayList.clear();
                        arrayList.addAll(ml0Var.k);
                        this.t3.remove(i - 1);
                        v2();
                        v4();
                        e5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final ml0 O2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                if (cp9Var.getEditText().isFocused() || (cp9Var.l() && cp9Var.h.isFocused())) {
                    return cp9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int O3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            ml0 ml0Var = (ml0) arrayList.get(i3);
            if (v3(ml0Var)) {
                i2++;
            } else if (ml0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void O4(View view) {
        xa9 U;
        int b;
        if (view == null || this.h3 == null || !this.k3 || (U = U(view)) == null || (b = U.b()) < 0 || this.g3.H(b) < 0) {
            return;
        }
        this.I3 = true;
        vk9 vk9Var = this.v3;
        if (vk9Var.w()) {
            vk9Var.e(false);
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
    public final void P1(TL_iv.PageBlock pageBlock) {
        uj9 uj9Var;
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.d();
        }
        ml0 O2 = O2();
        if (O2 == null) {
            O2 = this.k4;
        }
        ArrayList arrayList = this.t3;
        int indexOf = O2 != null ? arrayList.indexOf(O2) : -1;
        if (indexOf >= 0 && (O2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = ei9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) O2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            O2.k.add(Long.valueOf(a));
            O2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !O2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = O2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && O2.g == null && cp9.y(pageBlock2).isEmpty()) {
                O2.b = pageBlock;
                this.k4 = O2;
                if (j3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(O2) + 1;
                    if (indexOf2 >= arrayList.size() || C3(((ml0) arrayList.get(indexOf2)).b)) {
                        ml0 ml0Var = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            ml0Var.k.addAll(O2.k);
                        }
                        arrayList.add(indexOf2, ml0Var);
                        O2 = ml0Var;
                    } else {
                        O2 = (ml0) arrayList.get(indexOf2);
                    }
                }
                this.g3.O(false);
                uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.h();
                }
                post(new bk9(this, O2, b));
            }
        }
        ml0 ml0Var2 = new ml0(pageBlock, 0, 0);
        if (z) {
            ml0Var2.k.addAll(O2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, ml0Var2);
        } else {
            arrayList.add(ml0Var2);
        }
        O2 = ml0Var2;
        this.k4 = O2;
        if (j3(pageBlock)) {
        }
        this.g3.O(false);
        uj9Var = this.R3;
        if (uj9Var != null) {
        }
        post(new bk9(this, O2, b));
    }

    public final po9 P2() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return S2((vi9) findFocus);
        }
        return null;
    }

    public final void P4(ml0 ml0Var, n27 n27Var, lq6 lq6Var) {
        km9 km9Var = (km9) this.h4.remove(n27Var);
        if (km9Var != null) {
            km9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        gm9 gm9Var = (gm9) identityHashMap.remove(n27Var);
        if (gm9Var != null) {
            gm9Var.a();
        }
        n27Var.a = (byte) 1;
        n27Var.f = 0.0f;
        gm9 gm9Var2 = new gm9(this.n3, lq6Var, new wn3((ViewGroup) this, (Object) n27Var, (Object) ml0Var, (byte) 29));
        identityHashMap.put(n27Var, gm9Var2);
        if (gm9Var2.f || gm9Var2.h || gm9Var2.n) {
            return;
        }
        gm9Var2.f = true;
        int i = lq6Var.F;
        int i2 = lq6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(lq6Var.I, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        qhc qhcVar = null;
        r8 = null;
        ArrayList arrayList = null;
        qhcVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = lq6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            qhc qhcVar2 = new qhc();
            qhcVar2.a = 0L;
            qhcVar2.d = 0.0f;
            long j = 3000;
            qhcVar2.b = Math.min(3000L, lq6Var.t);
            while (true) {
                long j2 = qhcVar2.b;
                if (j2 <= 0) {
                    qhcVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    qhcVar2.b = j2 << 1;
                }
            }
            qhcVar2.e = j;
            qhcVar2.f = 1;
            qhcVar2.g = 0;
            qhcVar2.o = lq6Var.I;
            qhcVar2.q = (int) ((r5 / 1000.0f) * 115200.0f);
            qhcVar2.r = j;
            qhcVar2.n = 30;
            qhcVar2.v = j;
            qhcVar2.A = lq6Var.o;
            String str = lq6Var.k;
            if (str != null) {
                qhcVar2.B = str;
                ArrayList arrayList2 = lq6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = lq6Var.q;
                }
                qhcVar2.G = arrayList;
            } else {
                qhcVar2.B = lq6Var.j;
                qhcVar2.G = lq6Var.p;
            }
            qhcVar2.I = true;
            dq6 dq6Var = lq6Var.A;
            if (dq6Var != null) {
                int i5 = dq6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * dq6Var.e);
                i2 = (int) (i2 * dq6Var.f);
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
            qhcVar2.k = i7;
            qhcVar2.h = i7;
            qhcVar2.l = i8;
            qhcVar2.i = i8;
            qhcVar2.m = -1;
            qhcVar2.t = true;
            qhcVar2.c = 0L;
            qhcVar = qhcVar2;
        }
        gm9Var2.d = qhcVar;
        if (qhcVar == null || !qhcVar.b()) {
            gm9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(ad4.z(4), "rich_anim_" + rha.p() + ".mp4").getAbsolutePath();
        gm9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        s67 s67Var = new s67(gm9Var2.a, tL_message, null, false, false);
        gm9Var2.c = s67Var;
        s67Var.r0 = gm9Var2.d;
        op7 f3 = op7.f(gm9Var2.a);
        f3.a(gm9Var2, op7.a2);
        f3.a(gm9Var2, op7.b2);
        f3.a(gm9Var2, op7.c2);
        MediaController.z().j0(gm9Var2.c, false, false, false);
    }

    public final TLRPC.Document Q2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.t3.size(); i2++) {
            for (n27 n27Var : P3((ml0) this.t3.get(i2))) {
                if (n27Var != null && (document2 = n27Var.h) != null && document2.id == j) {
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
        HashMap hashMap = fm9.a;
        synchronized (fm9.class) {
            document = j != 0 ? (TLRPC.Document) fm9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void Q4(ml0 ml0Var, n27 n27Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        km9 km9Var = (km9) identityHashMap.remove(n27Var);
        if (km9Var != null) {
            km9Var.b();
        }
        km9 km9Var2 = new km9(this.n3, str, z, i, i2, i3, new uk9(this, n27Var, ml0Var));
        identityHashMap.put(n27Var, km9Var2);
        km9Var2.d();
    }

    public final void R1(ml0 ml0Var, lq6 lq6Var) {
        hl9 hl9Var;
        if (ml0Var == null || !B3(ml0Var.b)) {
            return;
        }
        String str = lq6Var.h;
        if (str == null) {
            str = lq6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        n27 S3 = S3(lq6Var, str2);
        boolean c = gm9.c(lq6Var);
        TL_iv.PageBlock pageblockvideo = (lq6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (z3(ml0Var.b)) {
            e3(ml0Var.b).add(pageblockvideo);
            ArrayList arrayList = ml0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ml0Var.h = arrayList;
            }
            arrayList.add(S3);
        } else {
            n27 n27Var = ml0Var.g;
            if (n27Var == null || n27Var.a == 0) {
                ml0Var.b = pageblockvideo;
                ml0Var.g = S3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = ml0Var.b.caption;
                ai9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(ml0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                ml0Var.h = arrayList3;
                arrayList3.add(ml0Var.g);
                ml0Var.h.add(S3);
                ml0Var.g = null;
                ml0Var.b = pageblockcollage;
            }
        }
        this.g3.O(false);
        q4(ml0Var);
        if (c) {
            P4(ml0Var, S3, lq6Var);
            hl9Var = this;
        } else {
            hl9Var = this;
            hl9Var.Q4(ml0Var, S3, str2, lq6Var.b, lq6Var.F, lq6Var.G, lq6Var.E);
        }
        uj9 uj9Var2 = hl9Var.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        hl9Var.p3.onContentChanged();
    }

    public final int R2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (!ml0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    ml0 ml0Var2 = (ml0) arrayList.get(i5);
                    if (v3(ml0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) ml0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (ml0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if (!C3(pageBlock) || j3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable R4(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        return E1 instanceof cp9 ? ((cp9) E1).getEditText().getText() : cp9.z(ml0Var.b);
    }

    public final void S1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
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
        U2(arrayList4, richMessage.blocks, this.u3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            y4((ml0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.t3;
        int size = arrayList5.size();
        ml0 O2 = O2();
        if (O2 != null && (indexOf = arrayList5.indexOf(O2)) >= 0) {
            TL_iv.PageBlock pageBlock = O2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && cp9.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        U3();
        v4();
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.onContentChanged();
        }
    }

    public final vi9 S4(int i, int i2) {
        View E4 = E4(i);
        if (E4 instanceof po9) {
            return ((po9) E4).n(i2);
        }
        return null;
    }

    public final ml0 T1(ml0 ml0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        ml0 ml0Var2 = (ml0) arrayList.get(i2);
        if (ml0Var2.t != 0) {
            return ml0Var2;
        }
        return null;
    }

    public final void T2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                cp9Var.f.K();
                cp9Var.h.K();
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).getEditText().K();
            }
        }
    }

    public final ml0 T3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i >= arrayList.size()) {
                return null;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (!ml0Var.i) {
                if (ml0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if (C3(pageBlock) && !j3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return ml0Var;
            }
            i += i2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0223  */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U1(int i, int i2, int i3, int i4, String[] strArr) {
        ncc nccVar;
        boolean z;
        String str;
        po9 po9Var;
        amb model;
        int max;
        int length;
        int length2;
        int i5;
        ?? r6;
        int length3;
        int i6;
        uj9 uj9Var;
        int i7 = i2;
        int i8 = i4;
        ml0 C4 = C4(i);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(C4);
        int indexOf2 = arrayList.indexOf(C4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        ml0 ml0Var = (ml0) arrayList.get(indexOf);
        ml0 ml0Var2 = (ml0) arrayList.get(indexOf2);
        vk9 vk9Var = this.v3;
        boolean z2 = true;
        if (indexOf == indexOf2 && v3(ml0Var)) {
            View E1 = E1(ml0Var);
            if (!(E1 instanceof ji9) || !(ml0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            vi9 editText = ((ji9) E1).getEditText();
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.d();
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
            int g = mk9.g(i7, i8, length4, 0);
            spannableStringBuilder.replace(g, ow6.A(i7, i8, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) ml0Var.b).title = ep9.f(spannableStringBuilder);
            int length5 = sb2.length() + g;
            vk9Var.e(false);
            uj9 uj9Var3 = this.R3;
            if (uj9Var3 != null) {
                uj9Var3.h();
            }
            post(new ik9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            nccVar = this.g3;
            z = z2;
            str = "";
            if (i10 > indexOf2) {
                uj9 uj9Var4 = this.R3;
                if (uj9Var4 != null) {
                    uj9Var4.d();
                }
                TL_iv.PageBlock pageBlock = ml0Var.b;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z4 = ml0Var2.b instanceof TL_iv.pageBlockTable;
                fl9 fl9Var = this.p3;
                if (z3) {
                    if (z4 && indexOf == indexOf2) {
                        int i11 = vk9Var.q0;
                        int i12 = vk9Var.t0;
                        View E12 = E1(ml0Var);
                        if ((E12 instanceof po9) && (model = (po9Var = (po9) E12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i11 == 0 && i12 == 0) {
                                TL_iv.PageBlock pageBlock2 = ml0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    uj9 uj9Var5 = this.R3;
                                    if (uj9Var5 != null) {
                                        uj9Var5.d();
                                    }
                                    String l = ep9.l(pageblocktable.title);
                                    int max2 = Math.max(0, Math.min(Math.min(i7, i8), l.length()));
                                    int max3 = Math.max(0, Math.min(Math.max(i7, i8), l.length()));
                                    StringBuilder sb3 = new StringBuilder();
                                    for (int i13 = 0; i13 < strArr.length; i13++) {
                                        if (i13 > 0) {
                                            sb3.append(' ');
                                        }
                                        sb3.append(strArr[i13]);
                                    }
                                    String sb4 = sb3.toString();
                                    String str2 = l.substring(0, max2) + sb4 + l.substring(max3);
                                    TL_iv.textPlain textplain = new TL_iv.textPlain();
                                    textplain.text = str2;
                                    pageblocktable.title = textplain;
                                    vi9 titleEditText = po9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    vk9Var.e(false);
                                    uj9 uj9Var6 = this.R3;
                                    if (uj9Var6 != null) {
                                        uj9Var6.h();
                                    }
                                    fl9Var.onContentChanged();
                                    post(new ik9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i14 = i11 - 1;
                                int i15 = i12 - 1;
                                int size = arrayList2.size();
                                if (i14 >= 0 && i14 < size && i15 >= 0 && i15 < size) {
                                    uj9 uj9Var7 = this.R3;
                                    if (uj9Var7 != null) {
                                        uj9Var7.d();
                                    }
                                    if (i14 > i15 || (i14 == i15 && i7 > i8)) {
                                        i8 = i7;
                                        i7 = i8;
                                        i15 = i14;
                                        i14 = i15;
                                    }
                                    StringBuilder sb5 = new StringBuilder();
                                    for (int i16 = 0; i16 < strArr.length; i16++) {
                                        if (i16 > 0) {
                                            sb5.append('\n');
                                        }
                                        sb5.append(strArr[i16]);
                                    }
                                    String sb6 = sb5.toString();
                                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) arrayList2.get(i14);
                                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) arrayList2.get(i15);
                                    if (i14 == i15) {
                                        String g2 = amb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i7, g2.length()));
                                        String str3 = g2.substring(0, max) + sb6 + g2.substring(Math.max(0, Math.min(i8, g2.length())));
                                        amb.c(pagetablecell, str3);
                                        so9 m = po9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g3 = amb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i7, g3.length()));
                                        String concat = g3.substring(0, max).concat(sb6);
                                        amb.c(pagetablecell, concat);
                                        so9 m2 = po9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i17 = i14 + 1; i17 < i15; i17++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i17);
                                            amb.c(pagetablecell3, "");
                                            so9 m3 = po9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g4 = amb.g(pagetablecell2);
                                        String substring = g4.substring(Math.max(0, Math.min(i8, g4.length())));
                                        amb.c(pagetablecell2, substring);
                                        so9 m4 = po9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i18 = length + max;
                                    vk9Var.e(false);
                                    uj9 uj9Var8 = this.R3;
                                    if (uj9Var8 != null) {
                                        uj9Var8.h();
                                    }
                                    post(new p59((Object) po9Var, (Object) pagetablecell, i18, (byte) 3));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z4) {
                    boolean j3 = j3(pageBlock);
                    boolean j32 = j3(ml0Var2.b);
                    if (j3) {
                        if (j32 && indexOf == indexOf2) {
                            KeyEvent.Callback E13 = E1(ml0Var);
                            if (E13 instanceof bi9) {
                                bi9 bi9Var = (bi9) E13;
                                vi9 captionEditText = bi9Var.getCaptionEditText();
                                uj9 uj9Var9 = this.R3;
                                if (uj9Var9 != null) {
                                    uj9Var9.d();
                                }
                                StringBuilder sb7 = new StringBuilder();
                                for (int i19 = 0; i19 < strArr.length; i19++) {
                                    if (i19 > 0) {
                                        sb7.append(' ');
                                    }
                                    sb7.append(strArr[i19]);
                                }
                                String sb8 = sb7.toString();
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(captionEditText.getText());
                                int length7 = spannableStringBuilder2.length();
                                int g5 = mk9.g(i7, i8, length7, 0);
                                spannableStringBuilder2.replace(g5, ow6.A(i7, i8, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                bi9Var.b();
                                int length8 = sb8.length() + g5;
                                vk9Var.e(false);
                                uj9 uj9Var10 = this.R3;
                                if (uj9Var10 != null) {
                                    uj9Var10.h();
                                }
                                post(new ik9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!j32) {
                        if (indexOf == indexOf2 && cp9.n(ml0Var.b) && vk9Var.q0 == z && vk9Var.t0 == z) {
                            View E14 = E1(ml0Var);
                            if (E14 instanceof cp9) {
                                cp9 cp9Var = (cp9) E14;
                                vi9 authorEditText = cp9Var.getAuthorEditText();
                                uj9 uj9Var11 = this.R3;
                                if (uj9Var11 != null) {
                                    uj9Var11.d();
                                }
                                StringBuilder sb9 = new StringBuilder();
                                for (int i20 = 0; i20 < strArr.length; i20++) {
                                    if (i20 > 0) {
                                        sb9.append(' ');
                                    }
                                    sb9.append(strArr[i20]);
                                }
                                String sb10 = sb9.toString();
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(authorEditText.getText());
                                int length9 = spannableStringBuilder3.length();
                                int g6 = mk9.g(i7, i8, length9, 0);
                                spannableStringBuilder3.replace(g6, ow6.A(i7, i8, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                cp9Var.v();
                                int length10 = sb10.length() + g6;
                                vk9Var.e(false);
                                uj9 uj9Var12 = this.R3;
                                if (uj9Var12 != null) {
                                    uj9Var12.h();
                                }
                                fl9Var.onContentChanged();
                                post(new ik9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z5 = cp9.z(ml0Var.b);
                        CharSequence z6 = indexOf == indexOf2 ? z5 : cp9.z(ml0Var2.b);
                        if (z5 == null) {
                            z5 = "";
                        }
                        if (z6 == null) {
                            z6 = "";
                        }
                        int max4 = Math.max(0, Math.min(i7, z5.length()));
                        int max5 = Math.max(0, Math.min(i8, z6.length()));
                        CharSequence subSequence = z5.subSequence(0, max4);
                        CharSequence subSequence2 = z6.subSequence(max5, z6.length());
                        if (strArr.length <= 1) {
                            str = strArr.length != 0 ? strArr[0] : "";
                            cp9.b(ml0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            cp9.b(ml0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            for (int i21 = 1; i21 < strArr.length - 1; i21++) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                String str4 = strArr[i21];
                                TL_iv.textPlain textplain2 = new TL_iv.textPlain();
                                textplain2.text = str4;
                                pageblockparagraph.text = textplain2;
                                int i22 = indexOf + i21;
                                int i23 = ml0Var.c;
                                int i24 = ml0Var.d;
                                if (i24 > 0) {
                                    i24 += i21;
                                }
                                arrayList.add(i22, new ml0(pageblockparagraph, i23, i24));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            cp9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i25 = ml0Var.c;
                            int i26 = ml0Var.d;
                            if (i26 > 0) {
                                i26 = (i26 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new ml0(pageblockparagraph2, i25, i26));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        v4();
                        ml0 ml0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (ml0) arrayList.get(indexOf);
                        byte b2 = 0;
                        vk9Var.e(false);
                        nccVar.O(false);
                        uj9 uj9Var13 = this.R3;
                        if (uj9Var13 != null) {
                            uj9Var13.h();
                        }
                        post(new dk9(this, ml0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            if (((ml0) arrayList.get(i10)).i || v3((ml0) arrayList.get(i10))) {
                break;
            }
            i10++;
            z2 = z;
        }
        int i27 = indexOf;
        while (i27 > 0 && F2(i27) > 0) {
            i27--;
        }
        int i28 = indexOf2;
        while (true) {
            i5 = i28 + 1;
            if (i5 >= arrayList.size() || F2(i5) <= 0) {
                break;
            }
            i28 = i5;
        }
        ml0 ml0Var4 = (ml0) arrayList.get(indexOf);
        ml0 ml0Var5 = (ml0) arrayList.get(indexOf2);
        boolean z7 = (i27 != indexOf || v3(ml0Var4) || ml0Var4.i) ? z : false;
        boolean z8 = (i28 != indexOf2 || v3(ml0Var5) || ml0Var5.i) ? z : false;
        StringBuilder sb11 = new StringBuilder();
        boolean z9 = z7;
        boolean z10 = z8;
        for (int i29 = 0; i29 < strArr.length; i29++) {
            if (i29 > 0) {
                sb11.append(' ');
            }
            sb11.append(strArr[i29]);
        }
        String sb12 = sb11.toString();
        uj9 uj9Var14 = this.R3;
        if (uj9Var14 != null) {
            uj9Var14.d();
        }
        if (!z9) {
            String y = cp9.y(ml0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i7, y.length())));
            if (!z10) {
                String y2 = cp9.y(ml0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i8, y2.length())));
            }
            cp9.c(ml0Var4.b, substring2 + sb12 + str);
            arrayList.subList(i27 + 1, i5).clear();
            length3 = sb12.length() + substring2.length();
        } else {
            if (z10) {
                arrayList.subList(i27, i5).clear();
                TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                TL_iv.textPlain textplain3 = new TL_iv.textPlain();
                textplain3.text = sb12;
                pageblockparagraph3.text = textplain3;
                r6 = 0;
                ml0Var4 = new ml0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i27, arrayList.size()), ml0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    i6 = length3;
                } else {
                    ml0Var4 = new ml0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(ml0Var4);
                    i6 = r6;
                }
                v4();
                vk9Var.e(r6);
                nccVar.O(r6);
                uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.h();
                }
                post(new dk9(this, ml0Var4, i6, (byte) 3));
                return z;
            }
            String y3 = cp9.y(ml0Var5.b);
            cp9.c(ml0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i8, y3.length())))));
            arrayList.subList(i27, i28).clear();
            length3 = sb12.length();
            ml0Var4 = ml0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        v4();
        vk9Var.e(r6);
        nccVar.O(r6);
        uj9Var = this.R3;
        if (uj9Var != null) {
        }
        post(new dk9(this, ml0Var4, i6, (byte) 3));
        return z;
    }

    public final void U3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (!ml0Var.k.isEmpty() && cp9.n(ml0Var.b)) {
                long a = ei9.a();
                TL_iv.RichText h = cp9.h(ml0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.u3.put(Long.valueOf(a), h);
                }
                ml0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = ml0Var.b.text;
                ml0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void V1() {
        cp9 cp9Var;
        ml0 ml0Var;
        zo9 zo9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cp9) && (ml0Var = (cp9Var = (cp9) childAt).y) != null && (zo9Var = cp9Var.E) != null) {
                cp9Var.d(ml0Var, zo9Var, cp9Var.F);
            }
        }
    }

    public final void V3(ml0 ml0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf < 0) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        ml0Var2.k.addAll(ml0Var.k);
        arrayList.add(indexOf + 1, ml0Var2);
        v4();
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        post(new bk9(this, ml0Var2, (byte) 24));
    }

    public final void V4() {
        int[] F4 = F4();
        if (F4 != null) {
            int i = F4[0];
            int i2 = F4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (F3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        ml0 ml0Var = (ml0) arrayList.get(i3);
                        boolean z = ml0Var.i;
                        ArrayList arrayList2 = ml0Var.k;
                        if (!z && !v3(ml0Var)) {
                            if (cp9.n(ml0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = ml0Var.b.text;
                                ml0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                te4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = ei9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        ml0 ml0Var2 = (ml0) arrayList.get(i4);
                        boolean z2 = ml0Var2.i;
                        ArrayList arrayList3 = ml0Var2.k;
                        if (!z2 && !v3(ml0Var2)) {
                            if (cp9.n(ml0Var2.b)) {
                                long a2 = ei9.a();
                                TL_iv.RichText h = cp9.h(ml0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.u3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = ml0Var2.b.text;
                                ml0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                v2();
                U3();
                v4();
                vk9 vk9Var = this.v3;
                boolean z3 = vk9Var != null && vk9Var.w();
                ml0 ml0Var3 = (ml0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                ml0 ml0Var4 = (ml0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.g3.O(false);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                if (z3) {
                    post(new bd8(this, ml0Var3, ml0Var4, (byte) 21));
                } else {
                    post(new bk9(this, ml0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean W1(int i, int i2) {
        vk9 vk9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] N3 = N3(max);
            int[] N32 = N3(max2);
            ml0 ml0Var = (ml0) this.V3.get(N3[0]);
            if (N3[0] == N32[0] || max == max2) {
                View E1 = E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    vi9 editText = cp9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(N3[1], length), Math.min(N32[1], length));
                }
            } else {
                View E12 = E1(ml0Var);
                View E13 = E1(this.V3.get(N32[0]));
                if ((E12 instanceof cp9) && (E13 instanceof cp9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        vk9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        vk9Var.W(i3, cp9.y(((ml0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    cp9 cp9Var2 = (cp9) E12;
                    int length2 = cp9Var2.getEditText().length();
                    if (N3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!vk9Var.i0(cp9Var2, 0, N3[1], length2)) {
                        cp9Var2.A();
                        return true;
                    }
                    vk9Var.a0(0, N32[1], (cp9) E13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList W2(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        hl9 hl9Var;
        int i4;
        int i5;
        hl9 hl9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            ml0 ml0Var = (ml0) arrayList2.get(i6);
            boolean z3 = ml0Var.i;
            ArrayList arrayList3 = ml0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    ml0 ml0Var2 = (ml0) arrayList2.get(i7);
                    if (ml0Var2.k.size() <= i3 || ((Long) ml0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> W2 = this.W2(i6, i7, i3 + 1, true);
                if (W2.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (W2.size() == 1 && (W2.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = W2.get(0).text != null ? W2.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = W2;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (v3(ml0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ml0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int O3 = this.O3(i6);
                pageblockdetails.blocks = this.W2(i6 + 1, Math.min(O3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = O3 + 1;
            } else {
                int i8 = ml0Var.c;
                if (i8 <= 0) {
                    H2(ml0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    hl9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (ml0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        hl9Var = this;
                    } else {
                        z2 = false;
                        hl9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock h2 = hl9Var.h2(i6, i8, i4, i5, z2, iArr);
                    hl9Var2 = hl9Var;
                    if (h2 != null) {
                        arrayList.add(h2);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = hl9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && x3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && x3((TL_iv.PageBlock) b10.g(1, arrayList))) {
                te4.v(1, arrayList);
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
    public final boolean W3(ml0 ml0Var, boolean z) {
        int i;
        boolean z2;
        vi9 editText;
        Editable text;
        int i2;
        uj9 uj9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            ArrayList arrayList2 = ml0Var.k;
            byte b = 1;
            if (A3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                Z4(ml0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = ml0Var.c;
            byte b2 = 2;
            int i4 = -1;
            ncc nccVar = this.g3;
            if (i3 > 0) {
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.d();
                }
                View E1 = E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    if (cp9Var.getEditText().isFocused()) {
                        i4 = cp9Var.getEditText().getSelectionEnd();
                    }
                }
                r2(indexOf);
                v4();
                if (!(findFocus() instanceof vi9)) {
                    nccVar.O(false);
                    uj9 uj9Var3 = this.R3;
                    if (uj9Var3 != null) {
                        uj9Var3.h();
                    }
                    post(new lk9(this, ml0Var, b));
                    return true;
                }
                V1();
                uj9 uj9Var4 = this.R3;
                if (uj9Var4 != null) {
                    uj9Var4.h();
                }
                if (i4 >= 0) {
                    post(new dk9(this, ml0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((ml0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            ml0 ml0Var2 = (ml0) arrayList.get(indexOf - 1);
                            if (ml0Var2.k.size() > size) {
                            }
                        }
                        uj9Var = this.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        v2();
                        v4();
                        if (findFocus() instanceof vi9) {
                            nccVar.O(false);
                            uj9 uj9Var5 = this.R3;
                            if (uj9Var5 != null) {
                                uj9Var5.h();
                            }
                            post(new lk9(this, ml0Var, b2));
                            return true;
                        }
                        e5();
                        uj9 uj9Var6 = this.R3;
                        if (uj9Var6 != null) {
                            uj9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((ml0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            ml0 ml0Var3 = (ml0) arrayList.get(i5);
                            if (ml0Var3.k.size() > size2) {
                            }
                        }
                    }
                    uj9Var = this.R3;
                    if (uj9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    v2();
                    v4();
                    if (findFocus() instanceof vi9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    ml0 ml0Var4 = (ml0) arrayList.get(i6);
                    if (ml0Var4.i && y3(ml0Var.b)) {
                        View E12 = E1(ml0Var);
                        if ((E12 instanceof cp9) && ((cp9) E12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                ml0 ml0Var5 = (ml0) arrayList.get(i8);
                                if (!ml0Var5.i) {
                                    if (v3(ml0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                uj9 uj9Var7 = this.R3;
                                if (uj9Var7 != null) {
                                    uj9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((ml0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, ml0Var);
                                ml0 ml0Var6 = (ml0) arrayList.get(indexOf - 2);
                                if (v3(ml0Var6) || ml0Var6.i || !O1(ml0Var6, ml0Var, i6)) {
                                    v4();
                                    e5();
                                }
                                uj9 uj9Var8 = this.R3;
                                if (uj9Var8 != null) {
                                    uj9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (v3(ml0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((ml0) arrayList.get(i2)).i && y3(ml0Var.b)) {
                        View E13 = E1(ml0Var);
                        if ((E13 instanceof cp9) && ((cp9) E13).getEditText().isFocused()) {
                            uj9 uj9Var9 = this.R3;
                            if (uj9Var9 != null) {
                                uj9Var9.d();
                            }
                            vi9 editText2 = ((cp9) E1(ml0Var)).getEditText();
                            CharSequence m = uw3.m(ep9.r(((TL_iv.pageBlockDetails) ml0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            cp9.b(ml0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            v4();
                            e5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            uj9 uj9Var10 = this.R3;
                            if (uj9Var10 != null) {
                                uj9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (v3(ml0Var4) || ml0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (v3(ml0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((ml0) arrayList.get(i)).i)) {
                            return true;
                        }
                        uj9 uj9Var11 = this.R3;
                        if (uj9Var11 != null) {
                            uj9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        v4();
                        nccVar.O(false);
                        uj9 uj9Var12 = this.R3;
                        if (uj9Var12 != null) {
                            uj9Var12.h();
                        }
                        post(new lk9(this, ml0Var4, (byte) 3));
                        return true;
                    }
                    boolean C3 = C3(ml0Var4.b);
                    uj9 uj9Var13 = this.R3;
                    byte b3 = 4;
                    if (C3) {
                        if (uj9Var13 != null) {
                            uj9Var13.d();
                        }
                        arrayList.remove(i6);
                        v4();
                        if (!(findFocus() instanceof vi9)) {
                            nccVar.O(false);
                            uj9 uj9Var14 = this.R3;
                            if (uj9Var14 != null) {
                                uj9Var14.h();
                            }
                            post(new lk9(this, ml0Var, b3));
                            return true;
                        }
                        e5();
                        uj9 uj9Var15 = this.R3;
                        if (uj9Var15 != null) {
                            uj9Var15.h();
                            return true;
                        }
                    } else {
                        if (uj9Var13 != null) {
                            uj9Var13.d();
                        }
                        if (!O1(ml0Var4, ml0Var, indexOf)) {
                            View E14 = E1(ml0Var4);
                            ArrayList arrayList5 = this.x4;
                            int indexOf2 = arrayList5.indexOf(ml0Var);
                            if (!(E14 instanceof cp9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = cp9.z(ml0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) cp9.z(ml0Var.b));
                                cp9.b(ml0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                v2();
                                v4();
                                nccVar.O(false);
                                uj9 uj9Var16 = this.R3;
                                if (uj9Var16 != null) {
                                    uj9Var16.h();
                                }
                                post(new dk9(this, ml0Var4, length2, (byte) 5));
                                return true;
                            }
                            cp9 cp9Var2 = (cp9) E14;
                            vi9 editText3 = cp9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = cp9.z(ml0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            cp9.b(ml0Var4.b, editText3.getText());
                            View E15 = E1(ml0Var);
                            if (!(E15 instanceof cp9) || (text = (editText = ((cp9) E15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            cp9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean v2 = v2();
                            v4();
                            if (v2) {
                                nccVar.O(false);
                                uj9 uj9Var17 = this.R3;
                                if (uj9Var17 != null) {
                                    uj9Var17.h();
                                }
                                post(new dk9(this, ml0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            nccVar.T();
                            s4(indexOf);
                            fa9 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            nccVar.s(indexOf2);
                            if ((ml0Var4.d > 0 || ml0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                nccVar.l(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new ck9(this, itemAnimator, (byte) 2));
                            uj9 uj9Var18 = this.R3;
                            if (uj9Var18 == null) {
                                return z2;
                            }
                            uj9Var18.h();
                            return z2;
                        }
                        uj9 uj9Var19 = this.R3;
                        if (uj9Var19 != null) {
                            uj9Var19.h();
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
    public final void W4(ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        ml0 ml0Var2;
        uj9 uj9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0) {
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.d();
            }
            ml0Var.b = pageBlock;
            ml0Var.c = i;
            ml0Var.d = i2;
            ml0Var.e = z;
            ml0Var.f = z2;
            v4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || C3(((ml0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (C3(pageBlock)) {
                if (B3(pageBlock) && ml0Var.g == null) {
                    ml0Var.g = new n27();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || C3(((ml0) arrayList.get(i4)).b)) {
                    ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, ml0Var2);
                } else {
                    ml0Var2 = (ml0) arrayList.get(i4);
                }
                if (ml0Var2 == ml0Var || z3 || C3(pageBlock) || !(findFocus() instanceof vi9)) {
                    this.g3.O(false);
                    uj9Var = this.R3;
                    if (uj9Var != null) {
                        uj9Var.h();
                    }
                    post(new bk9(this, ml0Var2, (byte) 17));
                }
                V1();
                uj9 uj9Var3 = this.R3;
                if (uj9Var3 != null) {
                    uj9Var3.h();
                }
                View E1 = E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(cp9Var.getEditText().length());
                    return;
                }
                return;
            }
            ml0Var2 = ml0Var;
            if (ml0Var2 == ml0Var) {
            }
            this.g3.O(false);
            uj9Var = this.R3;
            if (uj9Var != null) {
            }
            post(new bk9(this, ml0Var2, (byte) 17));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X1() {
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
            ml0 ml0Var = (ml0) arrayList6.get(i6);
            ArrayList arrayList7 = ml0Var.j;
            ArrayList arrayList8 = ml0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (ml0Var.i) {
                if (!arrayList.isEmpty()) {
                    te4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new ei9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((ei9) arrayList.get(i9));
                }
                int max = Math.max(i5, ml0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = ml0Var.d > 0 ? 1 : i5;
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
                            arrayList2.add(Long.valueOf(ei9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !C3(ml0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(ml0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new ei9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new ei9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (v3(ml0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) ml0Var.b).open;
                    ei9.a();
                    arrayList.add(new ei9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (cp9.n(ml0Var.b)) {
                    ei9.a();
                    arrayList7.add(new ei9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList X2() {
        return W2(0, this.t3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X3(ml0 ml0Var, boolean z) {
        int i;
        uj9 uj9Var;
        int indexOf = this.t3.indexOf(ml0Var);
        if (indexOf >= 0) {
            View E1 = E1(ml0Var);
            if (E1 instanceof cp9) {
                cp9 cp9Var = (cp9) E1;
                if (cp9Var.getEditText().isFocused()) {
                    i = cp9Var.getEditText().getSelectionEnd();
                    uj9Var = this.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    if (o3(indexOf, z, false)) {
                        v4();
                        if (findFocus() instanceof vi9) {
                            V1();
                        } else {
                            this.g3.O(false);
                        }
                        uj9 uj9Var2 = this.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new dk9(this, ml0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            uj9Var = this.R3;
            if (uj9Var != null) {
            }
            if (o3(indexOf, z, false)) {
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
    public final boolean X4() {
        po9 po9Var;
        int[] g5;
        int[] g52;
        ArrayList arrayList;
        boolean z;
        int length;
        bi9 bi9Var;
        cp9 cp9Var;
        int m;
        if (this.t3.isEmpty()) {
            return false;
        }
        vk9 vk9Var = this.v3;
        boolean w = vk9Var.w();
        SparseIntArray sparseIntArray = vk9Var.y0;
        bab babVar = vk9Var.m0;
        bpb bpbVar = null;
        if (w) {
            int i = vk9Var.p0;
            if (i == vk9Var.s0) {
                View E4 = E4(i);
                if ((E4 instanceof po9) && (((g5 = g5((po9Var = (po9) E4))) == null || vk9Var.q0 != 0 || vk9Var.r0 != 0 || vk9Var.t0 != g5[0] || vk9Var.u0 != g5[1]) && (g52 = g5(po9Var)) != null)) {
                    int i2 = g52[0];
                    int i3 = g52[1];
                    ArrayList arrayList2 = vk9Var.A0;
                    int c0 = vk9Var.c0(po9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        vk9Var.W = po9Var;
                        vk9Var.s0 = c0;
                        vk9Var.p0 = c0;
                        vk9Var.q0 = 0;
                        vk9Var.t0 = i2;
                        vk9Var.r0 = 0;
                        vk9Var.u0 = i3;
                        vk9Var.u = 0;
                        vk9Var.v = i3;
                        vk9Var.B0 = c0;
                        vk9Var.D0 = 0;
                        vk9Var.C0 = 0;
                        vk9Var.g0(po9Var, c0);
                        arrayList2.clear();
                        po9Var.k(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            vk9Var.a = ((mpb) arrayList2.get(0)).getX();
                            vk9Var.b = ((mpb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            vk9Var.a = ((mpb) arrayList2.get(0)).getX();
                            vk9Var.b = ((mpb) arrayList2.get(0)).getY();
                        }
                        npb npbVar = vk9Var.C;
                        if (npbVar != null) {
                            npbVar.setVisibility(0);
                        }
                        vk9Var.S();
                        vk9Var.v();
                        vk9Var.t();
                        hm.r(babVar);
                        hm.c3(babVar);
                        l3f l3fVar = vk9Var.D;
                        if (l3fVar != null) {
                            l3fVar.a(true);
                        }
                        po9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            vi9 N2 = N2();
            if (N2 != 0 && N2.getText() != null && (length = N2.getText().length()) > 0) {
                po9 S2 = S2(N2);
                if (S2 != null) {
                    if (N2 == S2.getTitleEditText()) {
                        m = 0;
                    } else {
                        so9 q = S2.q(N2);
                        m = q != null ? S2.m(q.b) : -1;
                    }
                    if (m >= 0) {
                        N2.setSelection(N2.getSelectionEnd());
                        z = vk9Var.i0(S2, m, 0, length);
                    }
                } else {
                    if (!(N2 instanceof bi9)) {
                        ViewParent parent = N2.getParent();
                        while (true) {
                            if (parent == null) {
                                bi9Var = null;
                                break;
                            }
                            if (parent instanceof bi9) {
                                bi9Var = (bi9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        bi9Var = (bi9) N2;
                    }
                    if (bi9Var instanceof bpb) {
                        N2.setSelection(N2.getSelectionEnd());
                        z = vk9Var.i0((bpb) bi9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = N2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                cp9Var = null;
                                break;
                            }
                            if (parent2 instanceof cp9) {
                                cp9Var = (cp9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (cp9Var != null) {
                            int i4 = N2 == cp9Var.getAuthorEditText() ? 1 : 0;
                            N2.setSelection(N2.getSelectionEnd());
                            z = vk9Var.i0(cp9Var, i4, 0, length);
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
            ml0 ml0Var = (ml0) arrayList.get(i5);
            long j = ml0Var.t;
            if (j != 0) {
                vk9Var.W(i5, ep9.l((TL_iv.RichText) this.u3.get(Long.valueOf(j))));
            } else {
                vk9Var.W(i5, cp9.y(ml0Var.b));
                if (cp9.n(ml0Var.b)) {
                    String l = ep9.l(cp9.h(ml0Var.b));
                    if (!l.isEmpty()) {
                        vk9Var.w0.put(65536 + i5, cpb.X(l));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        ml0 ml0Var2 = (ml0) arrayList.get(size);
        String l2 = (ml0Var2.t == 0 && cp9.n(ml0Var2.b)) ? ep9.l(cp9.h(ml0Var2.b)) : "";
        if (l2.isEmpty()) {
            vk9Var.h0(0, size);
            return true;
        }
        int length2 = l2.length();
        if (size >= 0) {
            if (vk9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= vk9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = vk9Var.F.getChildAt(i6);
                    if (childAt instanceof bpb) {
                        bpb bpbVar2 = (bpb) childAt;
                        if (vk9Var.c0(bpbVar2) == size) {
                            bpbVar = bpbVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            vk9Var.W = bpbVar;
            vk9Var.u = 0;
            vk9Var.v = length2;
            vk9Var.p0 = 0;
            vk9Var.s0 = size;
            vk9Var.q0 = 0;
            vk9Var.t0 = 1;
            vk9Var.r0 = 0;
            vk9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            vk9Var.B0 = 0;
            vk9Var.D0 = 0;
            vk9Var.C0 = 0;
            npb npbVar2 = vk9Var.C;
            if (npbVar2 != null) {
                npbVar2.setVisibility(0);
            }
            vk9Var.S();
            vk9Var.v();
            vk9Var.t();
            hm.r(babVar);
            hm.c3(babVar);
            l3f l3fVar2 = vk9Var.D;
            if (l3fVar2 != null) {
                l3fVar2.a(true);
            }
        }
        return true;
    }

    public final void Y1(s67 s67Var) {
        TLRPC.Document F0;
        if (s67Var == null || (F0 = s67Var.F0()) == null) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        ml0 ml0Var = new ml0(pageblockaudio, 0, 0);
        n27 n27Var = new n27();
        ml0Var.g = n27Var;
        n27Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = s67Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            n27 n27Var2 = ml0Var.g;
            n27Var2.i = F0;
            n27Var2.e = str;
            n27Var2.a = (byte) 1;
            n27Var2.f = 0.0f;
        } else {
            n27Var.h = F0;
            n27Var.i = F0;
            n27Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        s3(ml0Var);
        if (z) {
            n27 n27Var3 = ml0Var.g;
            String str2 = n27Var3.e;
            IdentityHashMap identityHashMap = this.h4;
            km9 km9Var = (km9) identityHashMap.remove(n27Var3);
            if (km9Var != null) {
                km9Var.b();
            }
            km9 km9Var2 = new km9(this.n3, str2, F0, new tk9(this, n27Var3, ml0Var));
            identityHashMap.put(n27Var3, km9Var2);
            km9Var2.d();
        }
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        this.p3.onContentChanged();
    }

    public final boolean Y2() {
        ArrayList arrayList = this.t3;
        ml0 ml0Var = arrayList.isEmpty() ? null : (ml0) b10.g(1, arrayList);
        if (ml0Var != null && !C3(ml0Var.b) && !ml0Var.i && !v3(ml0Var) && !I2(ml0Var.b)) {
            if (!(E1(ml0Var) instanceof cp9)) {
                return false;
            }
            c3(ml0Var);
            return true;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(ml0Var2);
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        post(new bk9(this, ml0Var2, (byte) 20));
        return true;
    }

    public final void Y3() {
        if (this.Q3) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.h();
        }
        this.p3.f();
        r4();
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
    public final boolean Y4(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        so9 m;
        int lineForVertical3;
        if (view != 0) {
            vk9 vk9Var = this.v3;
            if (!vk9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof cp9) {
                    cp9 cp9Var = (cp9) view;
                    vi9 vi9Var = cp9Var.h;
                    vi9 vi9Var2 = cp9Var.f;
                    LinearLayout linearLayout = cp9Var.b;
                    if (cp9.x(vi9Var2, vi9Var2.getLeft() + linearLayout.getLeft(), vi9Var2.getTop() + linearLayout.getTop(), left, top) || (vi9Var.getVisibility() == 0 && cp9.x(vi9Var, vi9Var.getLeft(), vi9Var.getTop(), left, top))) {
                        vk9Var.j0(cp9Var, left, top);
                        vk9Var.k0();
                        return true;
                    }
                } else if (view instanceof po9) {
                    po9 po9Var = (po9) view;
                    oo9 oo9Var = po9Var.x;
                    ll9 ll9Var = po9Var.s;
                    ro9 ro9Var = po9Var.w;
                    TL_iv.pageTableCell o = po9Var.o(left, top);
                    if (o != null && (m = ro9Var.m(o)) != null) {
                        vi9 vi9Var3 = m.a;
                        int scrollX = ll9Var.getScrollX() + (((left - ll9Var.getLeft()) - oo9Var.getLeft()) - ro9Var.getLeft());
                        int top2 = ((top - ll9Var.getTop()) - oo9Var.getTop()) - ro9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - vi9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - vi9Var3.getTop();
                        Layout layout = vi9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - vi9Var3.getPaddingTop();
                            int paddingLeft = left2 - vi9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    vi9 vi9Var4 = po9Var.r;
                    Layout layout2 = vi9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (vi9Var4.getPaddingLeft() + vi9Var4.getLeft());
                        int paddingTop2 = top - (vi9Var4.getPaddingTop() + vi9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof bi9) {
                    if (((bi9) view).a(left, top)) {
                        vk9Var.j0(view, left, top);
                        vk9Var.k0();
                        return true;
                    }
                } else if (view instanceof ji9) {
                    ji9 ji9Var = (ji9) view;
                    vi9 vi9Var5 = ji9Var.d;
                    Layout layout3 = vi9Var5.getLayout();
                    if (layout3 != null && vi9Var5.length() != 0) {
                        int paddingLeft3 = left - (vi9Var5.getPaddingLeft() + vi9Var5.getLeft());
                        int paddingTop3 = top - (vi9Var5.getPaddingTop() + vi9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int L = hm.L(24.0f);
                            int max = Math.max(0, (vi9Var5.getWidth() - vi9Var5.getPaddingLeft()) - vi9Var5.getPaddingRight());
                            float f5 = L;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                vk9Var.j0(ji9Var, left, top);
                                vk9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof am9) {
                    am9 am9Var = (am9) view;
                    if (am9Var.x != null) {
                        int[] iArr = new int[4];
                        am9Var.i(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            vk9Var.j0(view, left, top);
                            vk9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void Z1(String str) {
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
            a2(tL_document, str);
        }
    }

    public final void Z2(ml0 ml0Var, boolean z) {
        View E1 = E1(ml0Var);
        if (!(E1 instanceof ho9)) {
            a3(ml0Var, z);
            return;
        }
        vi9 vi9Var = ((ho9) E1).r;
        vi9Var.O();
        vi9Var.setSelection(z ? vi9Var.length() : 0);
    }

    public final void Z3() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        vi9 S4;
        int length5;
        int g5;
        int A6;
        boolean J3 = J3();
        vk9 vk9Var = this.v3;
        if (J3) {
            int i = vk9Var.p0;
            int i2 = vk9Var.q0;
            if (i2 != vk9Var.t0 || (S4 = S4(i, i2)) == null || (g5 = mk9.g(vk9Var.r0, vk9Var.u0, (length5 = S4.length()), 0)) >= (A6 = ow6.A(vk9Var.r0, vk9Var.u0, length5, 0))) {
                return;
            }
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            if (ep9.h(S4.getText(), g5, A6)) {
                ep9.n(S4.getText(), g5, A6);
                S4.f();
                i4(i, i2);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                r4();
            }
            S4.V1 = g5;
            S4.W1 = A6;
            S4.C();
            return;
        }
        if (w3()) {
            int i3 = vk9Var.p0;
            vi9 G2 = G2(i3);
            if (G2 == null || (g4 = mk9.g(vk9Var.r0, vk9Var.u0, (length4 = G2.length()), 0)) >= (A5 = ow6.A(vk9Var.r0, vk9Var.u0, length4, 0))) {
                return;
            }
            uj9 uj9Var3 = this.R3;
            if (uj9Var3 != null) {
                uj9Var3.d();
            }
            if (ep9.h(G2.getText(), g4, A5)) {
                ep9.n(G2.getText(), g4, A5);
                G2.f();
                g4(i3);
                uj9 uj9Var4 = this.R3;
                if (uj9Var4 != null) {
                    uj9Var4.h();
                }
                r4();
            }
            G2.V1 = g4;
            G2.W1 = A5;
            G2.C();
            return;
        }
        if (u3()) {
            int i4 = vk9Var.p0;
            vi9 q2 = q2(i4);
            if (q2 == null || (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = q2.length()), 0)) >= (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                return;
            }
            uj9 uj9Var5 = this.R3;
            if (uj9Var5 != null) {
                uj9Var5.d();
            }
            if (ep9.h(q2.getText(), g3, A3)) {
                ep9.n(q2.getText(), g3, A3);
                q2.f();
                f4(i4);
                uj9 uj9Var6 = this.R3;
                if (uj9Var6 != null) {
                    uj9Var6.h();
                }
                r4();
            }
            q2.V1 = g3;
            q2.W1 = A3;
            q2.C();
            return;
        }
        if (E3()) {
            int i5 = vk9Var.p0;
            vi9 m4 = m4(i5);
            if (m4 == null || (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = m4.length()), 0)) >= (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                return;
            }
            uj9 uj9Var7 = this.R3;
            if (uj9Var7 != null) {
                uj9Var7.d();
            }
            if (ep9.h(m4.getText(), g2, A2)) {
                ep9.n(m4.getText(), g2, A2);
                m4.f();
                h4(i5);
                uj9 uj9Var8 = this.R3;
                if (uj9Var8 != null) {
                    uj9Var8.h();
                }
                r4();
            }
            m4.V1 = g2;
            m4.W1 = A2;
            m4.C();
            return;
        }
        cp9 K4 = K4();
        if (K4 == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = K4.getEditText().length()), 0)) >= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
            return;
        }
        uj9 uj9Var9 = this.R3;
        if (uj9Var9 != null) {
            uj9Var9.d();
        }
        if (ep9.h(K4.getEditText().getText(), g, A)) {
            ep9.n(K4.getEditText().getText(), g, A);
            K4.getEditText().f();
            K4.w();
            uj9 uj9Var10 = this.R3;
            if (uj9Var10 != null) {
                uj9Var10.h();
            }
            r4();
        }
        vi9 editText = K4.getEditText();
        editText.V1 = g;
        editText.W1 = A;
        K4.getEditText().C();
    }

    public final void Z4(ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.t3;
        if (arrayList.indexOf(ml0Var2) < 0 || v3(ml0Var2) || ml0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = ml0Var2.b;
        if (pageBlock != pageBlock2 && y3(pageBlock2) && y3(pageBlock)) {
            cp9 s2 = s2(arrayList.indexOf(ml0Var2));
            cp9.b(pageBlock, s2 != null ? s2.getEditText().getText() : cp9.z(ml0Var2.b));
            TL_iv.RichText h = cp9.h(ml0Var2.b);
            if (h != null && cp9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        W4(ml0Var2, pageBlock, i, i2, z, z2);
    }

    public final void a2(TLRPC.Document document, String str) {
        if (document != null) {
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            ml0 ml0Var = new ml0(pageblockdocument, 0, 0);
            n27 n27Var = new n27();
            ml0Var.g = n27Var;
            n27Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                n27Var.h = document;
                n27Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !bq1.t(str)) {
                    return;
                }
                n27 n27Var2 = ml0Var.g;
                n27Var2.h = document;
                n27Var2.e = str;
                n27Var2.a = (byte) 1;
                n27Var2.f = 0.0f;
            }
            s3(ml0Var);
            if (z) {
                n27 n27Var3 = ml0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                km9 km9Var = (km9) identityHashMap.remove(n27Var3);
                if (km9Var != null) {
                    km9Var.b();
                }
                km9 km9Var2 = new km9(this.n3, str, document, new sk9(this, n27Var3, ml0Var, str));
                identityHashMap.put(n27Var3, km9Var2);
                km9Var2.d();
            }
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void a3(ml0 ml0Var, boolean z) {
        View E1 = E1(ml0Var);
        if (!(E1 instanceof po9)) {
            if (z && (E1 instanceof cp9)) {
                cp9 cp9Var = (cp9) E1;
                if (cp9Var.l()) {
                    cp9Var.f();
                    return;
                }
            }
            vi9 Q3 = Q3(E1);
            if (Q3 == null) {
                b3(ml0Var);
                return;
            }
            Q3.O();
            if (z) {
                Q3.setSelection(Q3.length());
                return;
            }
            return;
        }
        po9 po9Var = (po9) E1;
        vi9 vi9Var = po9Var.r;
        amb ambVar = po9Var.G;
        if (ambVar != null) {
            if (!z) {
                vi9Var.O();
                vi9Var.setSelection(0);
            } else {
                if (ambVar.g.isEmpty()) {
                    return;
                }
                so9 m = po9Var.w.m((TL_iv.pageTableCell) b10.g(1, po9Var.G.g));
                if (m != null) {
                    vi9 vi9Var2 = m.a;
                    vi9Var2.O();
                    vi9Var2.setSelection(vi9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a4(int i) {
        uj9 uj9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        uj9 uj9Var2;
        int i4;
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w()) {
            return;
        }
        boolean J3 = J3();
        fl9 fl9Var = this.p3;
        int i5 = 0;
        if (J3) {
            int i6 = vk9Var.p0;
            int i7 = vk9Var.q0;
            int i8 = vk9Var.t0;
            int i9 = vk9Var.r0;
            int i10 = vk9Var.u0;
            boolean I3 = I3(i, i6, i7, i9, i8, i10);
            int u2 = !I3 ? u2(i) : 0;
            uj9 uj9Var3 = this.R3;
            if (uj9Var3 != null) {
                uj9Var3.d();
            }
            this.Q3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                vi9 S4 = S4(i6, i11);
                if (S4 == null) {
                    i4 = i7;
                } else {
                    int length4 = S4.length();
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
                        if (I3) {
                            S4.b(i, max, max2);
                        } else {
                            if (u2 != 0) {
                                S4.b(u2, max, max2);
                            }
                            S4.a(i, max, max2);
                        }
                        S4.f();
                        S4.requestLayout();
                        i4(i6, i11);
                        z2 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.Q3 = false;
            if (z2 && (uj9Var2 = this.R3) != null) {
                uj9Var2.h();
            }
            fl9Var.f();
            if (z2) {
                r4();
                return;
            }
            return;
        }
        if (w3()) {
            int i15 = vk9Var.p0;
            vi9 G2 = G2(i15);
            if (G2 == null || (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = G2.length()), 0)) >= (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (G2.c(g3, A3) & i) == 0;
            uj9 uj9Var4 = this.R3;
            if (uj9Var4 != null) {
                uj9Var4.d();
            }
            this.Q3 = true;
            if (z3) {
                int u22 = u2(i);
                if (u22 != 0) {
                    G2.b(u22, g3, A3);
                }
                G2.a(i, g3, A3);
            } else {
                G2.b(i, g3, A3);
            }
            this.Q3 = false;
            g4(i15);
            G2.f();
            G2.requestLayout();
            uj9 uj9Var5 = this.R3;
            if (uj9Var5 != null) {
                uj9Var5.h();
            }
            fl9Var.f();
            r4();
            return;
        }
        if (u3()) {
            int i16 = vk9Var.p0;
            vi9 q2 = q2(i16);
            if (q2 == null || (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = q2.length()), 0)) >= (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (q2.c(g2, A2) & i) == 0;
            int u23 = z4 ? u2(i) : 0;
            uj9 uj9Var6 = this.R3;
            if (uj9Var6 != null) {
                uj9Var6.d();
            }
            this.Q3 = true;
            if (z4) {
                if (u23 != 0) {
                    q2.b(u23, g2, A2);
                }
                q2.a(i, g2, A2);
            } else {
                q2.b(i, g2, A2);
            }
            q2.f();
            q2.requestLayout();
            f4(i16);
            this.Q3 = false;
            uj9 uj9Var7 = this.R3;
            if (uj9Var7 != null) {
                uj9Var7.h();
            }
            fl9Var.f();
            r4();
            return;
        }
        boolean E3 = E3();
        int i17 = vk9Var.p0;
        if (E3) {
            vi9 m4 = m4(i17);
            if (m4 == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = m4.length()), 0)) >= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (m4.c(g, A) & i) == 0;
            int u24 = z5 ? u2(i) : 0;
            uj9 uj9Var8 = this.R3;
            if (uj9Var8 != null) {
                uj9Var8.d();
            }
            this.Q3 = true;
            if (z5) {
                if (u24 != 0) {
                    m4.b(u24, g, A);
                }
                m4.a(i, g, A);
            } else {
                m4.b(i, g, A);
            }
            m4.f();
            m4.requestLayout();
            h4(i17);
            this.Q3 = false;
            uj9 uj9Var9 = this.R3;
            if (uj9Var9 != null) {
                uj9Var9.h();
            }
            fl9Var.f();
            r4();
            return;
        }
        int i18 = vk9Var.s0;
        int i19 = vk9Var.r0;
        int i20 = vk9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.x4.size()) {
            return;
        }
        int i21 = i;
        boolean H3 = H3(i21, i17, i19, i18, i20);
        boolean z6 = !H3;
        int u25 = !H3 ? u2(i21) : 0;
        uj9 uj9Var10 = this.R3;
        if (uj9Var10 != null) {
            uj9Var10.d();
        }
        this.Q3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            ml0 C4 = C4(i22);
            if (C4 != null) {
                TL_iv.PageBlock pageBlock = C4.b;
                if (y3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    int f2 = f2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z7;
                    int i24 = i22 == i18 ? i20 : f2;
                    int max3 = Math.max(i5, Math.min(i23, f2));
                    int max4 = Math.max(i5, Math.min(i24, f2));
                    if (max3 >= max4) {
                        i2 = u25;
                        z7 = z;
                        i22++;
                        i21 = i;
                        u25 = i2;
                        i5 = 0;
                    } else {
                        cp9 s2 = s2(i22);
                        if (s2 != null) {
                            nn4 styleDelegate = s2.getStyleDelegate();
                            if (H3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (u25 != 0) {
                                    styleDelegate.b(u25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            s2.getEditText().f();
                            s2.getEditText().requestLayout();
                            s2.w();
                            i2 = u25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(cp9.z(C4.b));
                            if (H3 || u25 == 0) {
                                i2 = u25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = u25;
                                i3 = max3;
                                ep9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            ep9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            cp9.b(C4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        u25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = u25;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            u25 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.Q3 = i5;
        if (z8 && (uj9Var = this.R3) != null) {
            uj9Var.h();
        }
        fl9Var.f();
        if (z8) {
            r4();
        }
    }

    public final void a5(ml0 ml0Var, TL_iv.PageBlock pageBlock) {
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 == null) {
            return;
        }
        Z4(ml0Var2, pageBlock, ml0Var2.c, ml0Var2.d, ml0Var2.e, ml0Var2.f);
    }

    public final void b2(Uri uri) {
        if (uri != null) {
            ml0 ml0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.c(new j45(this, uri, startsWith, str2, i, ml0Var));
        }
    }

    public final void b3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            ((cp9) E1).A();
        } else if (E1 instanceof ji9) {
            ((ji9) E1).d.O();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b4(View view) {
        hl9 hl9Var;
        vi9 editText;
        vi9 vi9Var;
        gl9 gl9Var = null;
        if (i2()) {
            boolean J3 = J3();
            vk9 vk9Var = this.v3;
            if (J3) {
                int i = vk9Var.p0;
                int i2 = vk9Var.q0;
                if (i2 == vk9Var.t0) {
                    editText = S4(i, i2);
                    vi9Var = editText;
                    if (vi9Var != null) {
                        int length = vi9Var.length();
                        hl9Var = this;
                        gl9Var = new gl9(hl9Var, vi9Var, mk9.g(vk9Var.r0, vk9Var.u0, length, 0), ow6.A(vk9Var.r0, vk9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (w3()) {
                    editText = G2(vk9Var.p0);
                } else if (u3()) {
                    editText = q2(vk9Var.p0);
                } else if (E3()) {
                    editText = m4(vk9Var.p0);
                } else {
                    cp9 K4 = K4();
                    if (K4 != null) {
                        editText = K4.getEditText();
                    }
                }
                vi9Var = editText;
                if (vi9Var != null) {
                }
            }
            if (gl9Var == null) {
                hl9Var.m3(false);
                hl9Var.p3.H(gl9Var, view);
                return;
            }
            return;
        }
        hl9Var = this;
        if (gl9Var == null) {
        }
    }

    public final void b5(ml0 ml0Var, int i) {
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 == null) {
            return;
        }
        if (i == 0) {
            Z4(ml0Var2, ml0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, ml0Var2.c);
        int max2 = i == 2 ? Math.max(1, ml0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = ml0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        Z4(ml0Var2, pageBlock, max, max2, z, z && ml0Var2.f);
    }

    public final void c2(lq6 lq6Var) {
        hl9 hl9Var;
        String str = lq6Var.h;
        if (str == null) {
            str = lq6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        boolean c = gm9.c(lq6Var);
        ml0 ml0Var = new ml0((lq6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        ml0Var.g = S3(lq6Var, str2);
        s3(ml0Var);
        n27 n27Var = ml0Var.g;
        if (c) {
            P4(ml0Var, n27Var, lq6Var);
            hl9Var = this;
        } else {
            hl9Var = this;
            hl9Var.Q4(ml0Var, n27Var, str2, lq6Var.b, lq6Var.F, lq6Var.G, lq6Var.E);
        }
        uj9 uj9Var2 = hl9Var.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        hl9Var.p3.onContentChanged();
    }

    public final void c3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            cp9 cp9Var = (cp9) E1;
            cp9Var.A();
            vi9 editText = cp9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (E1 instanceof ji9) {
            ji9 ji9Var = (ji9) E1;
            ji9Var.d.O();
            vi9 editText2 = ji9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void c4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        vi9 S4;
        int length5;
        int g5;
        int A6;
        boolean J3 = J3();
        fl9 fl9Var = this.p3;
        vk9 vk9Var = this.v3;
        if (J3) {
            int i = vk9Var.p0;
            int i2 = vk9Var.q0;
            if (i2 != vk9Var.t0 || (S4 = S4(i, i2)) == null || (g5 = mk9.g(vk9Var.r0, vk9Var.u0, (length5 = S4.length()), 0)) >= (A6 = ow6.A(vk9Var.r0, vk9Var.u0, length5, 0))) {
                return;
            }
            boolean h = ep9.h(S4.getText(), g5, A6);
            uj9 uj9Var = this.R3;
            if (h) {
                if (uj9Var != null) {
                    uj9Var.d();
                }
                ep9.n(S4.getText(), g5, A6);
                S4.f();
                i4(i, i2);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                fl9Var.f();
                r4();
                return;
            }
            if (uj9Var != null) {
                uj9Var.d();
            }
            if (ep9.g(S4.getText(), g5, A6)) {
                ep9.m(S4.getText(), g5, A6);
                S4.f();
                i4(i, i2);
                uj9 uj9Var3 = this.R3;
                if (uj9Var3 != null) {
                    uj9Var3.h();
                }
                r4();
            }
            S4.V1 = g5;
            S4.W1 = A6;
            m3(false);
            I4(S4);
            return;
        }
        if (w3()) {
            int i3 = vk9Var.p0;
            vi9 G2 = G2(i3);
            if (G2 == null || (g4 = mk9.g(vk9Var.r0, vk9Var.u0, (length4 = G2.length()), 0)) >= (A5 = ow6.A(vk9Var.r0, vk9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = ep9.h(G2.getText(), g4, A5);
            uj9 uj9Var4 = this.R3;
            if (h2) {
                if (uj9Var4 != null) {
                    uj9Var4.d();
                }
                ep9.n(G2.getText(), g4, A5);
                G2.f();
                g4(i3);
                uj9 uj9Var5 = this.R3;
                if (uj9Var5 != null) {
                    uj9Var5.h();
                }
                fl9Var.f();
                r4();
                return;
            }
            if (uj9Var4 != null) {
                uj9Var4.d();
            }
            if (ep9.g(G2.getText(), g4, A5)) {
                ep9.m(G2.getText(), g4, A5);
                G2.f();
                g4(i3);
                uj9 uj9Var6 = this.R3;
                if (uj9Var6 != null) {
                    uj9Var6.h();
                }
                r4();
            }
            G2.V1 = g4;
            G2.W1 = A5;
            m3(false);
            I4(G2);
            return;
        }
        if (u3()) {
            int i4 = vk9Var.p0;
            vi9 q2 = q2(i4);
            if (q2 == null || (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = q2.length()), 0)) >= (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = ep9.h(q2.getText(), g3, A3);
            uj9 uj9Var7 = this.R3;
            if (h3) {
                if (uj9Var7 != null) {
                    uj9Var7.d();
                }
                ep9.n(q2.getText(), g3, A3);
                q2.f();
                f4(i4);
                uj9 uj9Var8 = this.R3;
                if (uj9Var8 != null) {
                    uj9Var8.h();
                }
                fl9Var.f();
                r4();
                return;
            }
            if (uj9Var7 != null) {
                uj9Var7.d();
            }
            if (ep9.g(q2.getText(), g3, A3)) {
                ep9.m(q2.getText(), g3, A3);
                q2.f();
                f4(i4);
                uj9 uj9Var9 = this.R3;
                if (uj9Var9 != null) {
                    uj9Var9.h();
                }
                r4();
            }
            q2.V1 = g3;
            q2.W1 = A3;
            m3(false);
            I4(q2);
            return;
        }
        if (E3()) {
            int i5 = vk9Var.p0;
            vi9 m4 = m4(i5);
            if (m4 == null || (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = m4.length()), 0)) >= (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = ep9.h(m4.getText(), g2, A2);
            uj9 uj9Var10 = this.R3;
            if (h4) {
                if (uj9Var10 != null) {
                    uj9Var10.d();
                }
                ep9.n(m4.getText(), g2, A2);
                m4.f();
                h4(i5);
                uj9 uj9Var11 = this.R3;
                if (uj9Var11 != null) {
                    uj9Var11.h();
                }
                fl9Var.f();
                r4();
                return;
            }
            if (uj9Var10 != null) {
                uj9Var10.d();
            }
            if (ep9.g(m4.getText(), g2, A2)) {
                ep9.m(m4.getText(), g2, A2);
                m4.f();
                h4(i5);
                uj9 uj9Var12 = this.R3;
                if (uj9Var12 != null) {
                    uj9Var12.h();
                }
                r4();
            }
            m4.V1 = g2;
            m4.W1 = A2;
            m3(false);
            I4(m4);
            return;
        }
        cp9 K4 = K4();
        if (K4 == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = K4.getEditText().length()), 0)) >= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = ep9.h(K4.getEditText().getText(), g, A);
        uj9 uj9Var13 = this.R3;
        if (h5) {
            if (uj9Var13 != null) {
                uj9Var13.d();
            }
            ep9.n(K4.getEditText().getText(), g, A);
            K4.getEditText().f();
            K4.w();
            uj9 uj9Var14 = this.R3;
            if (uj9Var14 != null) {
                uj9Var14.h();
            }
            fl9Var.f();
            r4();
            return;
        }
        if (uj9Var13 != null) {
            uj9Var13.d();
        }
        if (ep9.g(K4.getEditText().getText(), g, A)) {
            ep9.m(K4.getEditText().getText(), g, A);
            K4.getEditText().f();
            K4.w();
            uj9 uj9Var15 = this.R3;
            if (uj9Var15 != null) {
                uj9Var15.h();
            }
            r4();
        }
        vi9 editText = K4.getEditText();
        editText.V1 = g;
        editText.W1 = A;
        m3(false);
        I4(K4.getEditText());
    }

    public final ml0 c5() {
        vk9 vk9Var;
        int i;
        ml0 O2 = O2();
        return (O2 == null && (vk9Var = this.v3) != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0) ? C4(i) : O2;
    }

    public final void d2(po9 po9Var) {
        po9 po9Var2 = this.q4;
        if (po9Var2 != null && po9Var2 != po9Var) {
            LinkedHashSet linkedHashSet = po9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                po9Var2.w.invalidate();
                po9Var2.v();
            }
        }
        this.q4 = po9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        po9Var.setCellSelectionListener(this.u4);
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            vk9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void d3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            cp9 cp9Var = (cp9) E1;
            cp9Var.A();
            cp9Var.getEditText().setSelection(0);
        } else if (E1 instanceof ji9) {
            ji9 ji9Var = (ji9) E1;
            ji9Var.d.O();
            ji9Var.getEditText().setSelection(0);
        }
    }

    public final void d4() {
        vi9 editText;
        Runnable xj9Var;
        int length;
        final int g;
        final int A;
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (J3()) {
            int i = vk9Var.p0;
            int i2 = vk9Var.q0;
            if (i2 != vk9Var.t0) {
                return;
            }
            editText = S4(i, i2);
            xj9Var = new ek9(this, i, i2, (byte) 1);
        } else if (w3()) {
            int i3 = vk9Var.p0;
            editText = G2(i3);
            xj9Var = new wj9(this, i3, b2);
        } else if (u3()) {
            int i4 = vk9Var.p0;
            editText = q2(i4);
            xj9Var = new wj9(this, i4, b);
        } else if (E3()) {
            int i5 = vk9Var.p0;
            editText = m4(i5);
            xj9Var = new wj9(this, i5, (byte) 2);
        } else {
            cp9 K4 = K4();
            if (K4 == null) {
                return;
            }
            editText = K4.getEditText();
            xj9Var = new xj9(K4, b2);
        }
        final vi9 vi9Var = editText;
        final Runnable runnable = xj9Var;
        if (vi9Var == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = vi9Var.length()), 0)) > (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
            return;
        }
        Editable text = vi9Var.getText();
        int i6 = mn6.h;
        String str = null;
        if (text != null) {
            mn6[] mn6VarArr = (mn6[]) text.getSpans(g, A, mn6.class);
            if (mn6VarArr.length > 0) {
                str = mn6VarArr[0].a;
            }
        }
        if (str == null) {
            str = vi9Var.getText().subSequence(g, A).toString();
        }
        final float L = hm.L(rha.S0 + 4);
        int i7 = brb.G6;
        wqb wqbVar = this.o3;
        final int v0 = brb.v0(i7, wqbVar);
        y82.W(getContext(), str, new rfc() { // from class: jk9
            @Override // rfc
            public final void a(Object obj) {
                mn6 a;
                String str2 = (String) obj;
                hl9 hl9Var = hl9.this;
                hl9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = mn6.a(str2, v0, L)) == null) {
                    return;
                }
                uj9 uj9Var = hl9Var.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                vk9 vk9Var2 = hl9Var.v3;
                if (vk9Var2 != null) {
                    vk9Var2.e(false);
                }
                vi9 vi9Var2 = vi9Var;
                vi9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = vi9Var2.getText();
                int max = Math.max(0, Math.min(g, text2.length()));
                text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                runnable.run();
                uj9 uj9Var2 = hl9Var.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                hl9Var.p3.onContentChanged();
                int min = Math.min(max + 1, vi9Var2.length());
                vi9Var2.O();
                hl9Var.post(new ik9(vi9Var2, min, (byte) 3));
            }
        }, wqbVar);
    }

    public final void d5(float f, float f2) {
        TL_iv.pageTableCell o;
        po9 po9Var = this.q4;
        if (!this.J3 || po9Var == null || this.F3 != po9Var || (o = po9Var.o((int) ((f - po9Var.getLeft()) - getLeft()), (int) ((f2 - po9Var.getTop()) - getTop()))) == null || o == this.M3) {
            return;
        }
        this.M3 = o;
        po9Var.y(this.L3, o);
    }

    @Override // scc, u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        ml0 ml0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        ml0 ml0Var2;
        ml0 ml0Var3;
        float f;
        ml0 ml0Var4;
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
                ml0 ml0Var5 = (S < 0 || S >= arrayList.size()) ? null : (ml0) arrayList.get(S);
                if (ml0Var5 != null) {
                    ArrayList arrayList3 = ml0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    td9 td9Var = new td9(this);
                    this.y4 = td9Var;
                    td9Var.a(null, null, null, this.o3, 1);
                    x0f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    ml0 ml0Var6 = null;
                    ml0 ml0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            ml0Var = (S2 < 0 || S2 >= arrayList.size()) ? null : (ml0) arrayList.get(S2);
                            if (ml0Var != null) {
                                ArrayList arrayList4 = ml0Var.k;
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
                            ml0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            ml0Var2 = ml0Var6;
                            ml0Var3 = ml0Var7;
                            f = f3;
                        } else {
                            int n4 = n4(i6, ml0Var6, true);
                            l2 = l;
                            int n42 = n4(i6, ml0Var7, false);
                            if (f4 - f2 <= hm.L(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int L = hm.L(16.0f) * i6;
                                i2 = i6;
                                int L2 = hm.L(16.0f) + L;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = ow6.x(16.0f, getWidth(), L);
                                if (x - L2 > hm.L(8.0f)) {
                                    float floor = (float) Math.floor(rha.U0 / 3.0f);
                                    RectF rectF = hm.P;
                                    rectF.set(L2, n4 + f2, x, f4 - n42);
                                    ml0Var2 = ml0Var6;
                                    ml0Var3 = ml0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            ml0Var2 = ml0Var6;
                            ml0Var3 = ml0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            ml0Var7 = ml0Var3;
                            f3 = f;
                            ml0Var4 = ml0Var2;
                        } else {
                            if (z2) {
                                ml0Var4 = ml0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                ml0Var4 = ml0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (ml0Var == null || ml0Var != this.a4) {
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
                            ml0Var7 = ml0Var;
                        }
                        i7++;
                        ml0Var6 = ml0Var4;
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

    public final yk9 e2() {
        int i;
        int i2;
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w() || E3()) {
            return null;
        }
        ml0 C4 = C4(vk9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(C4);
        int indexOf2 = arrayList.indexOf(C4(vk9Var.s0));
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
            ml0 ml0Var = (ml0) arrayList.get(i3);
            if (ml0Var.i || v3(ml0Var)) {
                return null;
            }
        }
        return new yk9(this, i, i2, vk9Var.r0, vk9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        hl9 hl9Var;
        HashMap hashMap;
        ArrayList z4;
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
            vk9 vk9Var = this.v3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    z4 = z4(ol9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    hl9Var = this;
                }
                if (!z4.isEmpty()) {
                    ArrayList arrayList = this.t3;
                    hl9Var = this;
                    try {
                        if (hl9Var.N4(arrayList.indexOf(C4(vk9Var.p0)), arrayList.indexOf(C4(vk9Var.s0)), vk9Var.r0, vk9Var.u0, z4)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            hl9Var.u3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fd4.g(e, true);
                        coerceToText = itemAt.coerceToText(hl9Var.getContext());
                        if (coerceToText == null) {
                        }
                        hl9Var.U1(vk9Var.p0, vk9Var.r0, vk9Var.s0, vk9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(hl9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    hl9Var.U1(vk9Var.p0, vk9Var.r0, vk9Var.s0, vk9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            hl9Var = this;
            coerceToText = itemAt.coerceToText(hl9Var.getContext());
            if (coerceToText == null) {
            }
            hl9Var.U1(vk9Var.p0, vk9Var.r0, vk9Var.s0, vk9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        vk9 vk9Var2 = this.v3;
        if (!isEmpty) {
        }
        hl9Var = this;
        coerceToText = itemAt.coerceToText(hl9Var.getContext());
        if (coerceToText == null) {
        }
        hl9Var.U1(vk9Var2.p0, vk9Var2.r0, vk9Var2.s0, vk9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void e5() {
        cp9 cp9Var;
        ml0 ml0Var;
        zo9 zo9Var;
        fa9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cp9) && (ml0Var = (cp9Var = (cp9) childAt).y) != null && (zo9Var = cp9Var.E) != null) {
                cp9Var.d(ml0Var, zo9Var, cp9Var.F);
            }
        }
        post(new ck9(this, itemAnimator, b));
    }

    public final int f2(int i) {
        vi9 G2 = G2(i);
        if (G2 != null) {
            return G2.length();
        }
        cp9 s2 = s2(i);
        if (s2 != null) {
            return s2.getEditText().length();
        }
        ml0 C4 = C4(i);
        if (C4 == null) {
            return 0;
        }
        return cp9.y(C4.b).length();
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
    public final boolean f3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        po9 S2;
        int i2;
        po9 po9Var;
        ho9 ho9Var;
        ml0 ml0Var;
        int indexOf;
        boolean z2;
        int i3;
        vi9 Q3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        cp9 cp9Var;
        ml0 T3;
        int i5;
        boolean z3;
        int i6;
        int l4;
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
        ml0 O2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        uj9 uj9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        vk9 vk9Var = this.v3;
        boolean w = vk9Var.w();
        if (isCtrlPressed && !isAltPressed && (uj9Var = this.R3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    uj9Var.k();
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
                    c4();
                    return true;
                }
                if (i23 != 0) {
                    a4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            vk9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = vk9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                h5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = vk9Var.q();
                if (q2 != null && q2.length() > 0) {
                    h5(q2);
                }
                C2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                e4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                C2();
                return true;
            }
            if (keyCode == 66) {
                w4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                w4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.t3;
        if (!w && isShiftPressed && t3(keyCode) && (O2 = O2()) != null && (indexOf2 = arrayList2.indexOf(O2)) >= 0) {
            View E1 = E1(O2);
            if (E1 instanceof cp9) {
                cp9 cp9Var2 = (cp9) E1;
                vi9 editText = cp9Var2.getEditText();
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
                                    ml0 ml0Var2 = (ml0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        vk9Var.W(i22, cp9.y(((ml0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (vk9Var.i0(cp9Var2, 0, max, length2)) {
                                                KeyEvent.Callback E12 = E1(ml0Var2);
                                                if (E12 instanceof bpb) {
                                                    vk9Var.a0(0, 0, (bpb) E12);
                                                    break;
                                                } else {
                                                    x0(i21);
                                                    post(new bk9(this, ml0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (vk9Var.i0(cp9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback E13 = E1(ml0Var2);
                                            if (E13 instanceof bpb) {
                                                vk9Var.a0(0, E13 instanceof cp9 ? ((cp9) E13).getEditText().length() : 0, (bpb) E13);
                                                break;
                                            } else {
                                                x0(i21);
                                                post(new bk9(this, ml0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && t3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = vk9Var.B0;
                                        int i26 = vk9Var.D0;
                                        int i27 = vk9Var.C0;
                                        int i28 = vk9Var.p0;
                                        int i29 = vk9Var.q0;
                                        int i30 = vk9Var.r0;
                                        int i31 = vk9Var.s0;
                                        int i32 = vk9Var.t0;
                                        int i33 = vk9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View E4 = E4(i28);
                                        if (E4 != null) {
                                            if (E4 instanceof po9) {
                                                po9 po9Var2 = (po9) E4;
                                                amb model = po9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        vi9 n = po9Var2.n(i34);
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
                                                                            i16 = l4(i17);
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
                                                                                    vi9 n2 = po9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = po9Var2.getTitleEditText().length();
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
                                                                                int max2 = Math.max(1, amb.o(pagetablecell2)) + b4;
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
                                                                                i16 = l4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            vi9 n3 = po9Var2.n(i40);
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
                                                if (E4 instanceof cp9) {
                                                    Layout layout7 = ((cp9) E4).getEditText().getLayout();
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
                                                                        l4 = l4(i6);
                                                                        int i43 = l4;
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
                                                                    i8 = l4(i9);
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
                                                    if ((E4 instanceof ni9) || (E4 instanceof em9) || (E4 instanceof qh9) || (E4 instanceof yl9) || (E4 instanceof am9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    l4 = l4(i6);
                                                                    int i432 = l4;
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
                                                    x0(i11);
                                                }
                                                KeyEvent.Callback E42 = E4(i11);
                                                if (E42 instanceof bpb) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = vk9Var.a0(i12, i10, (bpb) E42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new om2(this, i11, i12, i10, (byte) 2));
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
                                    if (!w && !isShiftPressed && !z && !isAltPressed && t3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.x3 = z6 ? vk9Var.s0 : vk9Var.p0;
                                        this.y3 = z6 ? vk9Var.u0 : vk9Var.r0;
                                        this.z3 = z6 ? vk9Var.t0 : vk9Var.q0;
                                        vk9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!vk9Var.Z() && !X4())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof po9) {
                                                        po9Var = (po9) childAt;
                                                        if (!po9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    po9Var = null;
                                                }
                                            }
                                            ncc nccVar = this.g3;
                                            if (po9Var == null) {
                                                int indexOf3 = arrayList.indexOf(po9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!po9Var.t()) {
                                                            int R2 = R2(indexOf3 + 1, 1);
                                                            if (R2 < 0) {
                                                                ml0 ml0Var3 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(ml0Var3);
                                                                nccVar.O(false);
                                                                post(new bk9(this, ml0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new bk9(this, (ml0) arrayList.get(R2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int R22 = R2(indexOf3 - 1, -1);
                                                        if (R22 >= 0) {
                                                            post(new bk9(this, (ml0) arrayList.get(R22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof ho9) {
                                                            ho9Var = (ho9) childAt2;
                                                            if (!ho9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        ho9Var = null;
                                                    }
                                                }
                                                if (ho9Var != null) {
                                                    vi9 vi9Var = ho9Var.r;
                                                    int indexOf4 = this.x4.indexOf(ho9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = vi9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(vi9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            ml0 T32 = T3(indexOf4 + i5, i5);
                                                            if (T32 == null) {
                                                                ml0 ml0Var4 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(ml0Var4);
                                                                nccVar.O(false);
                                                                post(new bk9(this, ml0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new bk9(this, T32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (T3 = T3(indexOf4 - 1, -1)) != null) {
                                                            post(new bk9(this, T3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof cp9) {
                                                                cp9Var = (cp9) childAt3;
                                                                if (cp9Var.getEditText().isFocused() || (cp9Var.l() && cp9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof bi9) {
                                                                bi9 bi9Var = (bi9) childAt3;
                                                                if (bi9Var.getCaptionEditText().isFocused()) {
                                                                    ml0Var = bi9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof ji9) {
                                                                    ji9 ji9Var = (ji9) childAt3;
                                                                    if (ji9Var.getEditText().isFocused()) {
                                                                        ml0Var = ji9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            ml0Var = null;
                                                        }
                                                    }
                                                    ml0Var = cp9Var.getRow();
                                                    if (ml0Var != null && (indexOf = arrayList.indexOf(ml0Var)) >= 0) {
                                                        View E14 = E1(ml0Var);
                                                        boolean z8 = E14 instanceof cp9;
                                                        if (z8) {
                                                            final cp9 cp9Var3 = (cp9) E14;
                                                            vi9 vi9Var2 = cp9Var3.f;
                                                            vi9 vi9Var3 = cp9Var3.h;
                                                            if (cp9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!vi9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = cp9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = vi9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(vi9Var2.getSelectionEnd(), vi9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (vi9Var3.getVisibility() != 0) {
                                                                            vi9Var3.setVisibility(i4);
                                                                            cp9Var3.requestLayout();
                                                                        }
                                                                        vi9Var3.O();
                                                                        final byte b5 = 1;
                                                                        vi9Var3.post(new Runnable() { // from class: to9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                cp9 cp9Var4 = cp9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        vi9 vi9Var4 = cp9Var4.f;
                                                                                        Layout layout11 = vi9Var4.getLayout();
                                                                                        int length5 = vi9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        vi9Var4.setSelection(Math.max(0, Math.min(length5, vi9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        vi9 vi9Var5 = cp9Var4.h;
                                                                                        Layout layout12 = vi9Var5.getLayout();
                                                                                        int length6 = vi9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        vi9Var5.setSelection(Math.max(0, Math.min(length6, vi9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (vi9Var3.isFocused() && ((layout2 = cp9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(cp9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = vi9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(vi9Var3.getSelectionEnd(), vi9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        vi9Var2.O();
                                                                        vi9Var2.post(new Runnable() { // from class: to9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                cp9 cp9Var4 = cp9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        vi9 vi9Var4 = cp9Var4.f;
                                                                                        Layout layout112 = vi9Var4.getLayout();
                                                                                        int length5 = vi9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        vi9Var4.setSelection(Math.max(0, Math.min(length5, vi9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        vi9 vi9Var5 = cp9Var4.h;
                                                                                        Layout layout12 = vi9Var5.getLayout();
                                                                                        int length6 = vi9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        vi9Var5.setSelection(Math.max(0, Math.min(length6, vi9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    Q3 = Q3(E14);
                                                                } else {
                                                                    cp9 cp9Var4 = (cp9) E14;
                                                                    Q3 = (cp9Var4.l() && cp9Var4.h.isFocused()) ? cp9Var4.getAuthorEditText() : cp9Var4.getEditText();
                                                                }
                                                                if (Q3 != null && (layout = Q3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(Q3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            ml0 T1 = T1(ml0Var, -1);
                                                                            if (T1 != null) {
                                                                                post(new bk9(this, T1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int R23 = R2(i3 - 1, -1);
                                                                                if (R23 >= 0) {
                                                                                    post(new bk9(this, (ml0) arrayList.get(R23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        ml0 T12 = T1(ml0Var, 1);
                                                                        if (T12 != null) {
                                                                            post(new bk9(this, T12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int R24 = R2(i3 + 1, 1);
                                                                            if (R24 < 0) {
                                                                                ml0 ml0Var5 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(ml0Var5);
                                                                                nccVar.O(false);
                                                                                post(new bk9(this, ml0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new bk9(this, (ml0) arrayList.get(R24), (byte) 11));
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
                                                        if (Q3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(Q3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof vi9) {
                                                if ((S2 = S2((r3 = (vi9) findFocus))) != null) {
                                                    if (findFocus != S2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = vk9Var.p0;
                                            int i47 = vk9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    ml0 C4 = C4(i46);
                                                    if (C4 != null) {
                                                        X3(C4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(C4(i46));
                                                    int indexOf6 = arrayList.indexOf(C4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        p4(indexOf5, indexOf6, isShiftPressed);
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
                                    ml0 ml0Var22 = (ml0) arrayList2.get(i21);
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
                                        ncc nccVar2 = this.g3;
                                        if (po9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof vi9) && (S2 = S2((r3 = (vi9) findFocus))) != null) {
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

    public final void f4(int i) {
        KeyEvent.Callback E4 = E4(i);
        if (E4 instanceof bi9) {
            ((bi9) E4).b();
        }
    }

    public final void f5(ml0 ml0Var, String str) {
        ml0 ml0Var2;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                pageblockpreformatted.language = str;
                cp9 s2 = s2(this.t3.indexOf(ml0Var));
                if (s2 != null && (ml0Var2 = s2.y) != null) {
                    s2.J(ml0Var2.b, true);
                    s2.I = null;
                    s2.B();
                }
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
            }
        }
    }

    public final TL_iv.RichMessage g2() {
        if (!i3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> X2 = X2();
        if (X2.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = X2;
        richMessage.photos = z2();
        richMessage.documents = w2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0428  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g3(MotionEvent motionEvent) {
        boolean z;
        ml0 row;
        int i;
        po9 po9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        vk9 vk9Var = this.v3;
        View view = null;
        if (action == 0) {
            this.D3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.E3 = y;
            this.H3 = false;
            this.I3 = false;
            int i2 = (int) this.D3;
            int top = ((int) y) - getTop();
            po9 po9Var2 = this.q4;
            if (po9Var2 == null) {
                po9Var2 = P2();
            }
            if (po9Var2 != null && po9Var2.getParent() == this) {
                int left = i2 - po9Var2.getLeft();
                int top2 = top - po9Var2.getTop();
                if (po9Var2.r(left, top2) >= 0 || po9Var2.p(left, top2) >= 0) {
                    view = po9Var2;
                    this.F3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = vk9Var.w() && eventTime - this.N3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.D3 - this.O3) <= ((float) hm.L(24.0f)) && Math.abs(this.E3 - this.P3) <= ((float) hm.L(24.0f));
                    this.N3 = eventTime;
                    float f = this.D3;
                    this.O3 = f;
                    float f2 = this.E3;
                    this.P3 = f2;
                    if (!z && Y4(this.F3, f, f2)) {
                        this.I3 = true;
                        this.N3 = 0L;
                        bab babVar = vk9Var.m0;
                        if (!vk9Var.w()) {
                            return true;
                        }
                        vk9Var.i = false;
                        vk9Var.R = false;
                        vk9Var.k = false;
                        npb npbVar = vk9Var.C;
                        if (npbVar != null) {
                            npbVar.invalidate();
                        }
                        hm.r(babVar);
                        hm.c3(babVar);
                        return true;
                    }
                    if (this.F3 != null) {
                        Runnable runnable = this.G3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        p82 p82Var = new p82(this, b);
                        this.G3 = p82Var;
                        postDelayed(p82Var, ViewConfiguration.getLongPressTimeout());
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
            if (vk9Var.w()) {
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
                    d5(motionEvent.getX(), motionEvent.getY());
                    po9 po9Var3 = this.q4;
                    if (this.J3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.J3 = false;
                    this.L3 = null;
                    this.M3 = null;
                    this.K3 = po9Var3 != null && po9Var3.getSelectedCells().size() > 1;
                    if (po9Var3 != null && !po9Var3.I.isEmpty()) {
                        J4(po9Var3);
                    }
                    this.F3 = null;
                    this.I3 = false;
                    return true;
                }
                if (!this.H3 && !this.I3) {
                    View view2 = this.F3;
                    if (view2 instanceof po9) {
                        if (h3((po9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.F3 = null;
                            this.I3 = false;
                            return false;
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (po9Var = this.q4) != null) {
                    View view3 = this.F3;
                    if (view3 == po9Var) {
                        po9 po9Var4 = (po9) view3;
                        TL_iv.pageTableCell o = po9Var4.o((int) ((motionEvent.getX() - po9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - po9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.s4 >= 0 || this.t4 >= 0) {
                                K2();
                            } else {
                                LinkedHashSet linkedHashSet = po9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                po9Var4.w.invalidate();
                                po9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        K2();
                    }
                }
                boolean z2 = this.H3;
                ncc nccVar = this.g3;
                ArrayList arrayList = this.t3;
                if (!z2 && !this.I3 && this.F3 == null && !vk9Var.w() && this.q4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int x2 = ow6.x(60.0f, view4.getHeight(), Math.max(Math.max(this.Y3, this.W3), this.X3));
                        if (y2 >= paddingTop && y2 <= x2) {
                            ml0 ml0Var = arrayList.isEmpty() ? null : (ml0) b10.g(1, arrayList);
                            if (ml0Var == null || !ml0Var.k.isEmpty() || C3(ml0Var.b) || ml0Var.i || v3(ml0Var) || I2(ml0Var.b)) {
                                uj9 uj9Var = this.R3;
                                if (uj9Var != null) {
                                    uj9Var.d();
                                }
                                ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(ml0Var2);
                                nccVar.O(false);
                                uj9 uj9Var2 = this.R3;
                                if (uj9Var2 != null) {
                                    uj9Var2.h();
                                }
                                post(new bk9(this, ml0Var2, (byte) 18));
                            } else {
                                c3(ml0Var);
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && this.F3 == null && !vk9Var.w() && this.q4 == null) {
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
                            if (RecyclerView.S(childAt2) == 0) {
                                i = childAt2.getTop() + getTop();
                                break;
                            }
                            i5++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y3 >= hm.L(60.0f) + getTop() && y3 <= i) {
                                ml0 ml0Var3 = arrayList.isEmpty() ? null : (ml0) arrayList.get(0);
                                if (ml0Var3 == null || C3(ml0Var3.b) || ml0Var3.i || v3(ml0Var3) || I2(ml0Var3.b)) {
                                    uj9 uj9Var3 = this.R3;
                                    if (uj9Var3 != null) {
                                        uj9Var3.d();
                                    }
                                    ml0 ml0Var4 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, ml0Var4);
                                    nccVar.O(false);
                                    uj9 uj9Var4 = this.R3;
                                    if (uj9Var4 != null) {
                                        uj9Var4.h();
                                    }
                                    post(new bk9(this, ml0Var4, (byte) 15));
                                } else {
                                    d3(ml0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (this.F3 instanceof am9) && !vk9Var.w() && this.q4 == null && (row = ((am9) this.F3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        y82.W(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new i45(this, pageblockmath, (byte) 29), this.o3);
                    }
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
            if (action == 2) {
                if (this.J3 && this.F3 == this.q4) {
                    d5(motionEvent.getX(), motionEvent.getY());
                    this.H3 = true;
                    return true;
                }
                float x4 = motionEvent.getX() - this.D3;
                float y4 = motionEvent.getY() - this.E3;
                if ((y4 * y4) + (x4 * x4) > hm.L(8.0f) * hm.L(8.0f)) {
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
                    K2();
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
        }
        return false;
    }

    public final void g4(int i) {
        ml0 C4 = C4(i);
        vi9 G2 = G2(i);
        if (!v3(C4) || G2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) C4.b).title = ep9.f(G2.getText());
    }

    public vi9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return (vi9) findFocus;
        }
        return null;
    }

    public wl9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public cpb getTextSelectionHelper() {
        return this.v3;
    }

    public final TL_iv.PageBlock h2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        ml0 ml0Var;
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
            hl9 hl9Var = this;
            ArrayList arrayList2 = hl9Var.t3;
            ml0 ml0Var2 = (ml0) arrayList2.get(i9);
            if (ml0Var2.k.size() > i8 || (i5 = ml0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((ml0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean C3 = C3(ml0Var2.b);
            if (C3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = ml0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (C3) {
                H2(ml0Var2, arrayList3);
            }
            while (i11 < i7) {
                ml0 ml0Var3 = (ml0) arrayList2.get(i11);
                if (ml0Var3.k.size() > i8) {
                    break;
                }
                ml0Var = ml0Var2;
                int i12 = ml0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (ml0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        hl9 hl9Var2 = hl9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock h2 = hl9Var2.h2(i6, i12, i7, i8, z2, iArr2);
                        if (h2 != null) {
                            arrayList.add(h2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        hl9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        ml0Var2 = ml0Var;
                        arrayList3 = arrayList;
                    } else if (C3(ml0Var3.b)) {
                        H2(ml0Var3, arrayList3);
                        i11++;
                        ml0Var2 = ml0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            ml0Var = ml0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (C3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!C3) {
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
                    tL_pageListOrderedItemBlocks.num = bq1.n(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = ml0Var.e;
                    tL_pageListOrderedItemBlocks.checked = ml0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = ml0Var.e;
                    tL_pageListItemBlocks.checked = ml0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = bq1.n(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = ml0Var.e;
                tL_pageListOrderedItemText.checked = ml0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = ml0Var.e;
                tL_pageListItemText.checked = ml0Var.f;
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
    public final boolean h3(po9 po9Var, int i, int i2) {
        amb ambVar;
        amb ambVar2;
        int r = po9Var.r(i, i2);
        LinkedHashSet linkedHashSet = po9Var.I;
        ro9 ro9Var = po9Var.w;
        if (r >= 0) {
            int r2 = (ro9Var.v() && r == ro9Var.k()) ? ro9Var.r() : r;
            if (po9Var == this.q4 && (ambVar2 = po9Var.G) != null && r >= 0 && r2 >= r && r2 < ambVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        amb ambVar3 = po9Var.G;
                        if (i4 < ambVar3.c) {
                            if (!linkedHashSet.contains(ambVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                J4(po9Var);
                return true;
            }
            d2(po9Var);
            amb ambVar4 = po9Var.G;
            if (ambVar4 != null && r >= 0 && r2 >= r && r2 < ambVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        amb ambVar5 = po9Var.G;
                        if (i6 < ambVar5.c) {
                            TL_iv.pageTableCell pagetablecell = ambVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                ro9Var.invalidate();
                po9Var.v();
            }
            this.s4 = r;
            return true;
        }
        int p = po9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (ro9Var.u() && p == ro9Var.j()) ? ro9Var.q() : p;
        if (po9Var == this.q4 && (ambVar = po9Var.G) != null && p >= 0 && q >= p && q < ambVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    amb ambVar6 = po9Var.G;
                    if (i8 < ambVar6.b) {
                        if (!linkedHashSet.contains(ambVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            J4(po9Var);
            return true;
        }
        d2(po9Var);
        amb ambVar7 = po9Var.G;
        if (ambVar7 != null && p >= 0 && q >= p && q < ambVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    amb ambVar8 = po9Var.G;
                    if (i10 < ambVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = ambVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            ro9Var.invalidate();
            po9Var.v();
        }
        this.t4 = p;
        return true;
    }

    public final void h4(int i) {
        View E4 = E4(i);
        if (E4 instanceof cp9) {
            ((cp9) E4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        fd4.g(r0, r3);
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
    public final void h5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        vk9 vk9Var = this.v3;
        ml0 C4 = C4(vk9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(C4);
        int indexOf2 = arrayList.indexOf(C4(vk9Var.s0));
        int i4 = vk9Var.r0;
        int i5 = vk9Var.u0;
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
                    nl4 nl4Var = new nl4((byte) 1);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    ol9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, nl4Var, false, 0, hashMap);
                    nl4Var.b(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        fm9.a(y2(i2, i7), x2(i2, i7));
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
                nl4 nl4Var2 = new nl4((byte) 1);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                ol9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, nl4Var2, false, 0, hashMap2);
                nl4Var2.b(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            fd4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean i2() {
        vi9 editText;
        int length;
        int g;
        int A;
        Editable text;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && vk9Var.p0 == vk9Var.s0) {
            if (J3()) {
                int i = vk9Var.p0;
                int i2 = vk9Var.q0;
                if (i2 == vk9Var.t0) {
                    editText = S4(i, i2);
                    if (editText != null && (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = editText.length()), 0)) < (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (vl9 vl9Var : (vl9[]) text.getSpans(g, A, vl9.class)) {
                                if (text.getSpanStart(vl9Var) >= A || text.getSpanEnd(vl9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (w3()) {
                    editText = G2(vk9Var.p0);
                } else if (u3()) {
                    editText = q2(vk9Var.p0);
                } else if (E3()) {
                    editText = m4(vk9Var.p0);
                } else {
                    cp9 K4 = K4();
                    if (K4 != null) {
                        editText = K4.getEditText();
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
    public final boolean i3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (!cp9.y(ml0Var.b).isEmpty()) {
                break;
            }
            if (!B3(ml0Var.b)) {
                TL_iv.PageBlock pageBlock = ml0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (n27 n27Var : P3(ml0Var)) {
                if (n27Var.b() || n27Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = ml0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = ml0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = yl9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && T4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = ml0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void i4(int i, int i2) {
        so9 m;
        View E4 = E4(i);
        if (E4 instanceof po9) {
            po9 po9Var = (po9) E4;
            if (i2 == 0) {
                po9Var.w();
                return;
            }
            TL_iv.pageTableCell g = po9Var.g(i2);
            if (g == null || (m = po9Var.getGrid().m(g)) == null) {
                return;
            }
            amb.d(g, m.a.getText());
        }
    }

    public final boolean j2() {
        int[] H4 = H4();
        if (H4 == null) {
            return k2(B2());
        }
        for (int i = H4[0]; i <= H4[1]; i++) {
            if (k2((ml0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean k2(ml0 ml0Var) {
        ArrayList arrayList;
        int indexOf;
        if (ml0Var == null || (indexOf = (arrayList = this.t3).indexOf(ml0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        ml0 ml0Var2 = (ml0) arrayList.get(indexOf);
        if (ml0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = ml0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !A3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !l2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((ml0) arrayList.get(indexOf - 1)).c < ml0Var2.c) {
            return false;
        }
        return n3(indexOf);
    }

    public final boolean k3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = P3((ml0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((n27) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void k4(vi9 vi9Var) {
        if (vi9Var == null) {
            return;
        }
        vi9Var.d2 = this.r3;
        vi9Var.setInlineButtonContext(this.n3);
        vi9Var.setInlineButtonClickListener(new gk9(this));
    }

    public final boolean l2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.t3;
        return i < arrayList.size() && C3(((ml0) arrayList.get(i)).b) && ((ml0) arrayList.get(i - 1)).c >= 1;
    }

    public final void l3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                cp9Var.f.m();
                cp9Var.h.m();
            } else if (childAt instanceof po9) {
                po9 po9Var = (po9) childAt;
                ro9 ro9Var = po9Var.w;
                po9Var.r.m();
                for (int i2 = 0; i2 < ro9Var.getChildCount(); i2++) {
                    View childAt2 = ro9Var.getChildAt(i2);
                    if (childAt2 instanceof so9) {
                        ((so9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).getEditText().m();
            }
        }
    }

    public final int l4(int i) {
        Layout layout;
        View E4 = E4(i);
        if (!(E4 instanceof cp9) || (layout = ((cp9) E4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean m2() {
        int[] H4 = H4();
        if (H4 == null) {
            return n2(B2());
        }
        for (int i = H4[0]; i <= H4[1]; i++) {
            if (n2((ml0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m3(boolean z) {
        vk9 vk9Var = this.v3;
        if (vk9Var != null) {
            if (z) {
                vk9Var.e(false);
            } else {
                hm.r(vk9Var.m0);
                vk9Var.t();
            }
        }
        if (z) {
            T2();
        } else {
            l3();
        }
    }

    public final vi9 m4(int i) {
        View E4 = E4(i);
        if (E4 instanceof cp9) {
            return ((cp9) E4).getAuthorEditText();
        }
        return null;
    }

    public final boolean n2(ml0 ml0Var) {
        ArrayList arrayList;
        int indexOf;
        return ml0Var != null && (indexOf = (arrayList = this.t3).indexOf(ml0Var)) >= 0 && ml0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((ml0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean n3(int i) {
        return ((ml0) this.t3.get(i)).c + 1 <= ye7.t1(this.n3).m4.i0.f() + (-6);
    }

    public final boolean o2() {
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            return uj9Var.e || !uj9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean o3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                ml0 ml0Var = (ml0) arrayList.get(i);
                if (z) {
                    if (ml0Var.c > 0) {
                        r2(i);
                        return true;
                    }
                } else if (ml0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || A3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || l2(i)) && n3(i)) {
                        ml0 ml0Var2 = i > 0 ? (ml0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            ml0Var.c = ml0Var2.c;
                            ml0Var.d = ml0Var2.d > 0 ? 1 : 0;
                            ml0Var.e = false;
                            ml0Var.f = false;
                            return true;
                        }
                        ml0Var.c = 1;
                        if (ml0Var2 != null && ml0Var2.d > 0) {
                            i2 = 1;
                        }
                        ml0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((ml0) arrayList.get(i - 1)).c >= ml0Var.c)) && n3(i)) {
                    ml0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.S3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View G = findFocus == null ? null : G(findFocus);
            if (G != null) {
                int L = (hm.L(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (L > 0) {
                    post(new wj9(this, L, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final void p2(ml0 ml0Var, n27 n27Var) {
        fl9 fl9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (n27Var != null) {
            km9 km9Var = (km9) identityHashMap2.remove(n27Var);
            if (km9Var != null) {
                km9Var.b();
            }
            gm9 gm9Var = (gm9) identityHashMap.remove(n27Var);
            if (gm9Var != null) {
                gm9Var.a();
            }
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            t4(ml0Var, n27Var);
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            fl9Var.onContentChanged();
            return;
        }
        for (n27 n27Var2 : P3(ml0Var)) {
            km9 km9Var2 = (km9) identityHashMap2.remove(n27Var2);
            if (km9Var2 != null) {
                km9Var2.b();
            }
            gm9 gm9Var2 = (gm9) identityHashMap.remove(n27Var2);
            if (gm9Var2 != null) {
                gm9Var2.a();
            }
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0) {
            uj9 uj9Var3 = this.R3;
            if (uj9Var3 != null) {
                uj9Var3.d();
            }
            arrayList.remove(indexOf);
            this.g3.O(true);
            uj9 uj9Var4 = this.R3;
            if (uj9Var4 != null) {
                uj9Var4.h();
            }
        }
        fl9Var.onContentChanged();
    }

    public final void p3(boolean z) {
        ml0 B2;
        int[] H4 = H4();
        if (H4 != null) {
            int i = H4[0];
            int i2 = H4[1];
            if (i != i2) {
                p4(i, i2, z);
                return;
            }
            B2 = (ml0) this.t3.get(i);
        } else {
            B2 = B2();
        }
        if (B2 != null) {
            X3(B2, z);
        }
    }

    public final boolean p4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (o3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    ml0 ml0Var = (ml0) arrayList.get(i);
                    if (ml0Var.c >= 1 && (i == 0 || ((ml0) arrayList.get(i - 1)).c < ml0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (o3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    v4();
                    if (findFocus() instanceof vi9) {
                        V1();
                    } else {
                        this.g3.O(false);
                    }
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final vi9 q2(int i) {
        KeyEvent.Callback E4 = E4(i);
        if (E4 instanceof bi9) {
            return ((bi9) E4).getCaptionEditText();
        }
        return null;
    }

    public final void q3(ml0 ml0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = ml0Var.k;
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
                ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                ml0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    ml0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = go9.b;
                ebc K = ebc.K(go9.class);
                K.H = ml0Var2;
                K.I = this.n4;
                arrayList2.add(K);
                this.x4.add(ml0Var2);
            }
        }
    }

    public final void q4(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof em9) {
            em9 em9Var = (em9) E1;
            ArrayList arrayList = em9Var.E;
            if (em9Var.a != null) {
                em9Var.p();
                if (em9Var.a0 >= arrayList.size()) {
                    em9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                em9Var.q(false);
                em9Var.requestLayout();
                em9Var.invalidate();
            }
        }
    }

    public final void r2(int i) {
        ml0 ml0Var;
        int i2;
        ArrayList arrayList = this.t3;
        ml0 ml0Var2 = (ml0) arrayList.get(i);
        int i3 = ml0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        ml0Var2.c = i4;
        if (i4 == 0) {
            ml0Var2.d = 0;
            ml0Var2.e = false;
            ml0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (ml0Var = (ml0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                ml0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r3() {
        uj9 uj9Var;
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        ml0 ml0Var = new ml0(pageblockdetails, 0, 0);
        ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        ml0 ml0Var3 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        ml0Var3.i = true;
        ml0 O2 = O2();
        ArrayList arrayList = this.t3;
        int indexOf = O2 != null ? arrayList.indexOf(O2) : -1;
        if (O2 != null) {
            TL_iv.PageBlock pageBlock = O2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && O2.g == null && !O2.i && cp9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, ml0Var3);
                arrayList.add(indexOf, ml0Var2);
                arrayList.add(indexOf, ml0Var);
                this.g3.O(false);
                uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.h();
                }
                post(new bk9(this, ml0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, ml0Var3);
        arrayList.add(indexOf, ml0Var2);
        arrayList.add(indexOf, ml0Var);
        this.g3.O(false);
        uj9Var = this.R3;
        if (uj9Var != null) {
        }
        post(new bk9(this, ml0Var, (byte) 19));
    }

    public final void r4() {
        post(new p82(this, (byte) 3));
    }

    public final cp9 s2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (m instanceof cp9) {
            return (cp9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s3(ml0 ml0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = ml0Var.k;
        ml0 O2 = O2();
        if (O2 == null) {
            O2 = this.k4;
        }
        ArrayList arrayList2 = this.t3;
        int indexOf3 = O2 != null ? arrayList2.indexOf(O2) : -1;
        if (indexOf3 < 0 || !(O2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = ei9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) O2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            O2.k.add(Long.valueOf(a));
            O2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !O2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(O2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = O2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && O2.g == null && cp9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, ml0Var);
                this.k4 = ml0Var;
                indexOf = arrayList2.indexOf(ml0Var);
                if (indexOf < arrayList2.size() - 1 || C3(((ml0) arrayList2.get(indexOf + 1)).b)) {
                    ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        ml0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, ml0Var2);
                }
                this.g3.O(!z);
                indexOf2 = arrayList2.indexOf(ml0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || C3(((ml0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new bk9(this, (ml0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, ml0Var);
        } else {
            arrayList2.add(ml0Var);
        }
        this.k4 = ml0Var;
        indexOf = arrayList2.indexOf(ml0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        ml0 ml0Var22 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, ml0Var22);
        this.g3.O(!z);
        indexOf2 = arrayList2.indexOf(ml0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void s4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            ml0 ml0Var = (ml0) arrayList.get(max);
            if (ml0Var.c > 0) {
                View E1 = E1(ml0Var);
                if (E1 instanceof cp9) {
                    ((cp9) E1).F();
                }
            }
        }
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(s67 s67Var) {
        this.q3 = s67Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        U2(arrayList, mm9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((ml0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final void t2() {
        E2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new uj9(this.w4);
        D4();
        this.R3.j();
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.N();
        }
    }

    public final void t4(ml0 ml0Var, n27 n27Var) {
        if (ml0Var == null) {
            return;
        }
        if (!z3(ml0Var.b)) {
            u4(ml0Var);
            return;
        }
        ArrayList e3 = e3(ml0Var.b);
        ArrayList arrayList = ml0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(n27Var) : -1;
        if (indexOf >= 0) {
            ml0Var.h.remove(indexOf);
            if (e3 != null && indexOf < e3.size()) {
                e3.remove(indexOf);
            }
        }
        if (ml0Var.h.isEmpty()) {
            u4(ml0Var);
            return;
        }
        int size = ml0Var.h.size();
        ncc nccVar = this.g3;
        if (size != 1) {
            nccVar.O(true);
            q4(ml0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = ml0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) e3.get(0);
        ml0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        ml0Var.g = (n27) ml0Var.h.get(0);
        ml0Var.h = null;
        nccVar.O(true);
        q4(ml0Var);
    }

    public final boolean u3() {
        int i;
        vk9 vk9Var = this.v3;
        if (vk9Var == null || !vk9Var.w() || (i = vk9Var.p0) != vk9Var.s0 || i < 0 || i >= this.x4.size()) {
            return false;
        }
        return E4(i) instanceof bi9;
    }

    public final void u4(ml0 ml0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean v2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            boolean z = ml0Var.i;
            ArrayList arrayList2 = ml0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new y01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ml0 ml0Var2 = (ml0) arrayList.get(i3);
            ArrayList arrayList3 = ml0Var2.k;
            if (arrayList3.size() == 1 && (ml0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = ml0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    ml0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void v4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (ml0Var.c > 0 && ml0Var.d > 0 && !C3(ml0Var.b)) {
                int i2 = ml0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    ml0 ml0Var2 = (ml0) arrayList.get(i4);
                    int i5 = ml0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !C3(ml0Var2.b)) {
                        if (ml0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                ml0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList w2() {
        TLRPC.Document document;
        n27 n27Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            ml0 ml0Var = (ml0) arrayList2.get(i);
            if ((ml0Var.b instanceof TL_iv.pageBlockDocument) && (n27Var = ml0Var.g) != null && n27Var.b() && (document2 = ml0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) ml0Var.b).document_id = document2.id;
            }
            for (n27 n27Var2 : P3(ml0Var)) {
                if (n27Var2.b() && (document = n27Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(n27Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean w3() {
        int i;
        vk9 vk9Var = this.v3;
        return vk9Var != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0 && v3(C4(i));
    }

    public final void w4(String str) {
        vk9 vk9Var = this.v3;
        U1(vk9Var.p0, vk9Var.r0, vk9Var.s0, vk9Var.u0, str.split("\n", -1));
    }

    public final ArrayList x2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                if (n27Var.b() && (document = n27Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(n27Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final n27 x4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document Q2 = Q2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (Q2 != null) {
                n27 n27Var = new n27();
                n27Var.c = true;
                n27Var.a = (byte) 2;
                n27Var.h = Q2;
                n27Var.i = Q2;
                return n27Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document Q22 = Q2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (Q22 != null) {
                n27 n27Var2 = new n27();
                n27Var2.d = true;
                n27Var2.a = (byte) 2;
                n27Var2.h = Q22;
                return n27Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document Q23 = Q2(pageblockvideo.video_id);
                if (Q23 != null) {
                    n27 n27Var3 = new n27();
                    n27Var3.b = true;
                    n27Var3.a = (byte) 2;
                    n27Var3.h = Q23;
                    n27Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < Q23.attributes.size(); i++) {
                        if (Q23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) Q23.attributes.get(i);
                            n27Var3.j = tL_documentAttributeVideo.w;
                            n27Var3.k = tL_documentAttributeVideo.h;
                            return n27Var3;
                        }
                    }
                    return n27Var3;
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
                            for (n27 n27Var4 : P3((ml0) this.t3.get(i2))) {
                                if (n27Var4 != null && (photo = n27Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = fm9.a;
                            synchronized (fm9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) fm9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    n27 n27Var5 = new n27();
                    n27Var5.a = (byte) 2;
                    n27Var5.g = photo;
                    n27Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
                    if (w != null) {
                        n27Var5.j = w.w;
                        n27Var5.k = w.h;
                    }
                    return n27Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList y2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                if (n27Var.b() && (photo = n27Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(n27Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void y4(ml0 ml0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 == null || ml0Var == null || (pageBlock = ml0Var.b) == null) {
            return;
        }
        boolean z3 = z3(pageBlock);
        TL_iv.PageBlock pageBlock2 = ml0Var.b;
        if (!z3) {
            n27 x4 = x4(pageBlock2);
            if (x4 != null) {
                ml0Var.g = x4;
                return;
            }
            return;
        }
        ArrayList e3 = e3(pageBlock2);
        ml0Var.h = new ArrayList();
        if (e3 != null) {
            for (int i = 0; i < e3.size(); i++) {
                n27 x42 = x4((TL_iv.PageBlock) e3.get(i));
                ArrayList arrayList = ml0Var.h;
                if (x42 == null) {
                    x42 = new n27();
                }
                arrayList.add(x42);
            }
        }
    }

    public final ArrayList z2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                if (n27Var.b() && (photo = n27Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(n27Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList z4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ml0 ml0Var = (ml0) obj;
            boolean z3 = z3(ml0Var.b);
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (z3) {
                ArrayList e3 = e3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (e3 != null) {
                    int size2 = e3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = e3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        n27 x4 = x4(pageBlock2);
                        if (x4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(x4);
                        }
                    }
                    e3.clear();
                    e3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    ml0Var.h = arrayList4;
                    arrayList2.add(ml0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                n27 x42 = x4(pageBlock);
                if (x42 != null) {
                    ml0Var.g = x42;
                    arrayList2.add(ml0Var);
                }
            } else {
                arrayList2.add(ml0Var);
            }
        }
        return arrayList2;
    }
}
