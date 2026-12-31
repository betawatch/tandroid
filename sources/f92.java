// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f92 extends e implements ss7 {
    public final Paint H;
    public pgf I;
    public final ArrayList J;
    public final ArrayList K;
    public final LinkedHashMap L;
    public final ArrayList M;
    public final LinkedHashMap N;
    public final ArrayList O;
    public boolean P;
    public int Q;
    public final int R;
    public boolean S;
    public boolean T;
    public zn0 U;
    public final lqb V;
    public final long W;
    public int X;
    public int Y;
    public iqb Z;
    public boolean a;
    public osd a0;
    public d92 b;
    public int b0;
    public ke c;
    public int c0;
    public cf0 d;
    public boolean d0;
    public vre e;
    public final x82 e0;
    public hse f;
    public c92 h;
    public hqa n;
    public vre r;
    public mhf s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public f92(long j, lqb lqbVar) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.k2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new x82(this, (byte) 1);
        this.W = j;
        this.V = lqbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (k0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03ce A[EDGE_INSN: B:54:0x03ce->B:55:0x03ce BREAK  A[LOOP:1: B:42:0x0339->B:53:0x0339], SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        int i3;
        ArrayList<qqc> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(rf6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        pgf pgfVar = new pgf(this, new z82(this, b2), null, null);
        this.I = pgfVar;
        pgfVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        o2a o2aVar = new o2a(this, context);
        o2aVar.setFocusableInTouchMode(true);
        o2aVar.requestFocus();
        vre vreVar = new vre(context);
        this.e = vreVar;
        vreVar.setHeight(56);
        vre vreVar2 = this.e;
        bwe.h(vreVar2.e.h ? ave.Z5 : ave.Y5, null, vreVar2);
        this.e.setTypeface(pm.o());
        this.e.d(ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: a92
            public final /* synthetic */ f92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vre vreVar3;
                byte b3 = b2;
                byte b4 = 2;
                boolean z2 = false;
                f92 f92Var = this.b;
                switch (b3) {
                    case 0:
                        if (f92Var.e.e.h && (vreVar3 = f92Var.r) != null && vreVar3.e.h) {
                            f92Var.r0();
                        }
                        if (!f92Var.e.e.h) {
                            z2 = f92Var.a;
                            b4 = 1;
                        }
                        f92Var.p0(b4, z2, true);
                        break;
                    case 1:
                        f92Var.r0();
                        break;
                    default:
                        if (!f92Var.s.U) {
                            osd osdVar = f92Var.a0;
                            if (osdVar != null) {
                                int i4 = osdVar.level;
                                int i5 = f92Var.b0;
                                if (i4 < i5) {
                                    s99.f(-f92Var.W, i5, osdVar);
                                    break;
                                }
                            }
                            vre vreVar4 = f92Var.r;
                            Boolean valueOf = (vreVar4 == null || !f92Var.V.paid_media_allowed) ? null : Boolean.valueOf(vreVar4.e.h);
                            f92Var.s.setLoading(true);
                            f92Var.Q = f92Var.c0;
                            gg7 messagesController = f92Var.getMessagesController();
                            long j = f92Var.W;
                            int i6 = f92Var.c0;
                            ArrayList o0 = f92Var.o0(false);
                            int i7 = f92Var.Y;
                            f92Var.X = i7;
                            messagesController.Y4(j, i6, o0, i7, valueOf, new y82(f92Var, b4), new x82(f92Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        hse hseVar = new hse(12, this.resourceProvider, context);
        this.f = hseVar;
        aa6 textView = hseVar.getTextView();
        int i4 = ave.v6;
        bwe.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(rf6.M0(2131745940, null));
        xi5 xi5Var = new xi5(context);
        xi5Var.setText(rf6.M0(2131753713, null));
        bwe.h(ave.X5, null, xi5Var);
        xi5Var.setTextSize(15.0f);
        xi5Var.setTopMargin(14);
        i0(xi5Var, false);
        wue resourceProvider = getResourceProvider();
        int i5 = this.R;
        c92 c92Var = new c92(this, context, resourceProvider, i5);
        this.h = c92Var;
        c92Var.setOnFocused(new x82(this, (byte) 4));
        i0(this.h, false);
        hse hseVar2 = new hse(12, this.resourceProvider, context);
        bwe.X(hseVar2.getTextView(), i4, null);
        hseVar2.setText(pm.S2(rf6.M0(2131745937, null), ave.Rc, 0, new x82(this, (byte) 5), getResourceProvider()));
        i0(hseVar2, true);
        xi5 xi5Var2 = new xi5(context, this.resourceProvider);
        xi5Var2.setText(rf6.M0(2131748273, null));
        i0(xi5Var2, false);
        this.n = new hqa(context, this.resourceProvider);
        lqb lqbVar = this.V;
        if (!(lqbVar instanceof lrb) ? (lqbVar.flags2 & TLObject.FLAG_13) != 0 : (lqbVar.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.B3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = lqbVar.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        hqa hqaVar = this.n;
        int f = getMessagesController().r4.B3.f();
        gqa gqaVar = new gqa();
        gqaVar.a = 1;
        gqaVar.b = f;
        gqaVar.e = new qba((byte) 15);
        hqaVar.d(i, gqaVar, new y82(this, (byte) 3));
        i0(this.n, false);
        hse hseVar3 = new hse(12, this.resourceProvider, context);
        hseVar3.setTopPadding(12);
        hseVar3.setBottomPadding(16);
        hseVar3.setText(rf6.M0(2131748272, null));
        i0(hseVar3, true);
        if (lqbVar.paid_media_allowed) {
            vre vreVar3 = new vre(context);
            this.r = vreVar3;
            vreVar3.f(rf6.M0(2131752342, null), false, false);
            i0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: a92
                public final /* synthetic */ f92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    vre vreVar32;
                    byte b3 = b;
                    byte b4 = 2;
                    boolean z2 = false;
                    f92 f92Var = this.b;
                    switch (b3) {
                        case 0:
                            if (f92Var.e.e.h && (vreVar32 = f92Var.r) != null && vreVar32.e.h) {
                                f92Var.r0();
                            }
                            if (!f92Var.e.e.h) {
                                z2 = f92Var.a;
                                b4 = 1;
                            }
                            f92Var.p0(b4, z2, true);
                            break;
                        case 1:
                            f92Var.r0();
                            break;
                        default:
                            if (!f92Var.s.U) {
                                osd osdVar = f92Var.a0;
                                if (osdVar != null) {
                                    int i42 = osdVar.level;
                                    int i52 = f92Var.b0;
                                    if (i42 < i52) {
                                        s99.f(-f92Var.W, i52, osdVar);
                                        break;
                                    }
                                }
                                vre vreVar4 = f92Var.r;
                                Boolean valueOf = (vreVar4 == null || !f92Var.V.paid_media_allowed) ? null : Boolean.valueOf(vreVar4.e.h);
                                f92Var.s.setLoading(true);
                                f92Var.Q = f92Var.c0;
                                gg7 messagesController = f92Var.getMessagesController();
                                long j = f92Var.W;
                                int i6 = f92Var.c0;
                                ArrayList o0 = f92Var.o0(false);
                                int i7 = f92Var.Y;
                                f92Var.X = i7;
                                messagesController.Y4(j, i6, o0, i7, valueOf, new y82(f92Var, b4), new x82(f92Var, (byte) 3));
                                break;
                            }
                            break;
                    }
                }
            });
            hse hseVar4 = new hse(12, this.resourceProvider, context);
            bwe.X(hseVar4.getTextView(), i4, null);
            hseVar4.setTopPadding(12);
            hseVar4.setBottomPadding(70);
            hseVar4.setText(pm.d4(rf6.M0(2131752341, null), new x82(this, (byte) 6)));
            i0(hseVar4, true);
        } else {
            hseVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        bwe.s(this.x, ave.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, g2i.e(-1, -1, ws7.D1));
        mhf mhfVar = new mhf(getResourceProvider(), context, true);
        this.s = mhfVar;
        mhfVar.f();
        mhf mhfVar2 = this.s;
        mhfVar2.getClass();
        mhfVar2.i(new SpannableStringBuilder(rf6.M0(2131745919, null)), false, true);
        mhfVar2.p0 = new SpannableStringBuilder("l");
        fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
        fn2Var.n = 1;
        mhfVar2.p0.setSpan(fn2Var, 0, 1, 33);
        final byte b3 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: a92
            public final /* synthetic */ f92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vre vreVar32;
                byte b32 = b3;
                byte b4 = 2;
                boolean z2 = false;
                f92 f92Var = this.b;
                switch (b32) {
                    case 0:
                        if (f92Var.e.e.h && (vreVar32 = f92Var.r) != null && vreVar32.e.h) {
                            f92Var.r0();
                        }
                        if (!f92Var.e.e.h) {
                            z2 = f92Var.a;
                            b4 = 1;
                        }
                        f92Var.p0(b4, z2, true);
                        break;
                    case 1:
                        f92Var.r0();
                        break;
                    default:
                        if (!f92Var.s.U) {
                            osd osdVar = f92Var.a0;
                            if (osdVar != null) {
                                int i42 = osdVar.level;
                                int i52 = f92Var.b0;
                                if (i42 < i52) {
                                    s99.f(-f92Var.W, i52, osdVar);
                                    break;
                                }
                            }
                            vre vreVar4 = f92Var.r;
                            Boolean valueOf = (vreVar4 == null || !f92Var.V.paid_media_allowed) ? null : Boolean.valueOf(vreVar4.e.h);
                            f92Var.s.setLoading(true);
                            f92Var.Q = f92Var.c0;
                            gg7 messagesController = f92Var.getMessagesController();
                            long j = f92Var.W;
                            int i6 = f92Var.c0;
                            ArrayList o0 = f92Var.o0(false);
                            int i7 = f92Var.Y;
                            f92Var.X = i7;
                            messagesController.Y4(j, i6, o0, i7, valueOf, new y82(f92Var, b4), new x82(f92Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        o2aVar.addView(this.I);
        o2aVar.addView(this.w, g2i.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, g2i.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        s0();
        ke keVar = new ke(this, context);
        this.c = keVar;
        keVar.setVisibility(4);
        o2aVar.addView(this.c, g2i.e(-1, -2, 80));
        this.U = new zn0(0, new dig(this), t43.f, 350L, false);
        t0();
        u0();
        zsb zsbVar = lqbVar.available_reactions;
        boolean z2 = zsbVar instanceof atb;
        ArrayList arrayList2 = this.O;
        ArrayList arrayList3 = this.M;
        LinkedHashMap linkedHashMap = this.L;
        if (z2) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
            int size = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    spannableStringBuilder3 = spannableStringBuilder4;
                    break;
                }
                Object obj = arrayList2.get(i7);
                i7++;
                s99.a((blb) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            p0(0, this.a, false);
            z = true;
        } else {
            if (!(zsbVar instanceof ctb)) {
                boolean z3 = zsbVar instanceof btb;
                if (z3 && lqbVar.paid_media_allowed && lqbVar.paid_reactions_available) {
                    i2 = 2;
                    p0(2, this.a, false);
                } else {
                    if (z3) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                        int size2 = arrayList2.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size2) {
                                spannableStringBuilder = spannableStringBuilder5;
                                z = true;
                                break;
                            }
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            s99.a((blb) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
                            spannableStringBuilder = spannableStringBuilder5;
                            z = true;
                            i8++;
                            if (i8 >= i5) {
                                break;
                            }
                            spannableStringBuilder5 = spannableStringBuilder;
                        }
                        this.h.append(spannableStringBuilder);
                        i2 = 2;
                        p0(2, this.a, false);
                        this.e.f(rf6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (lqbVar.paid_media_allowed && lqbVar.paid_reactions_available) {
                            r0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = o2aVar;
                        return o2aVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(rf6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (lqbVar.paid_media_allowed) {
                    r0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = o2aVar;
                return o2aVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<qqc> arrayList4 = ((ctb) zsbVar).reactions;
            int size3 = arrayList4.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    break;
                }
                qqc qqcVar = arrayList4.get(i11);
                i11++;
                qqc qqcVar2 = qqcVar;
                if (!(qqcVar2 instanceof vqc)) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    if (qqcVar2 instanceof uqc) {
                        uqc uqcVar = (uqc) qqcVar2;
                        d92 d92Var = this.b;
                        i3 = i11;
                        pn e = s99.e(document, Long.valueOf(uqcVar.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(uqcVar.document_id), e);
                        arrayList3.add(Long.valueOf(uqcVar.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (d92Var != null) {
                            d92Var.w(Long.valueOf(uqcVar.document_id), false);
                        }
                        i10++;
                        if (i10 < i5) {
                            break;
                        }
                        i11 = i3;
                        arrayList4 = arrayList;
                        document = null;
                        spannableStringBuilder6 = spannableStringBuilder2;
                    }
                } else {
                    blb blbVar = (blb) getMediaDataController().r.get(((vqc) qqcVar2).emoticon);
                    if (blbVar != null) {
                        s99.a(blbVar, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
                        spannableStringBuilder2 = spannableStringBuilder6;
                        i10++;
                    } else {
                        continue;
                    }
                }
                arrayList = arrayList4;
                i3 = i11;
                if (i10 < i5) {
                }
            }
            this.h.append(spannableStringBuilder2);
            p0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(rf6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (lqbVar.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = o2aVar;
        return o2aVar;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var == null || fo5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.I;
    }

    public final void i0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(pn pnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(pnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            pn[] pnVarArr = (pn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), pn.class);
            for (pn pnVar2 : pnVarArr) {
                pnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean k0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        osd osdVar = this.a0;
        final byte b2 = 0;
        if (osdVar != null && osdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131743248, "UnsavedChanges");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745938, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(rf6.M0(2131754169, "ApplyTheme"), new te(this) { // from class: w82
                public final /* synthetic */ f92 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b3 = b;
                    f92 f92Var = this.b;
                    switch (b3) {
                        case 0:
                            f92Var.finishFragment();
                            break;
                        default:
                            f92Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131751329, null), new te(this) { // from class: w82
                public final /* synthetic */ f92 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b3 = b2;
                    f92 f92Var = this.b;
                    switch (b3) {
                        case 0:
                            f92Var.finishFragment();
                            break;
                        default:
                            f92Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void l0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = o0(true).size();
        this.b0 = size;
        if (this.a0.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            j41.b0(this).Q(R.raw.chats_infotip, 36, pm.X2(rf6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.b0);
    }

    public final void m0() {
        if (this.S) {
            this.S = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            }
            ws7.e().k(ws7.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean n0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, pn.class);
        for (pn pnVar : pnVarArr) {
            this.L.remove(Long.valueOf(pnVar.documentId));
            this.M.remove(Long.valueOf(pnVar.documentId));
            this.b.z(Long.valueOf(pnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        l0(false);
        return true;
    }

    public final ArrayList o0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.M;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.O;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        uqc uqcVar = new uqc();
                        uqcVar.document_id = l.longValue();
                        arrayList.add(uqcVar);
                        arrayList2.add(uqcVar);
                        break;
                    }
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    blb blbVar = (blb) obj2;
                    if (l.longValue() == blbVar.activate_animation.id) {
                        vqc vqcVar = new vqc();
                        vqcVar.emoticon = blbVar.reaction;
                        arrayList.add(vqcVar);
                        break;
                    }
                }
            }
        }
        return z ? arrayList2 : arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                m0();
                return false;
            }
        } else if (!k0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gg7 messagesController = getMessagesController();
        long j = this.W;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            iqb S = wi7.c0(this.currentAccount).S(j);
            this.Z = S;
            if (S != null) {
                getMessagesController().f4(true, this.Z);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().j(-j, new y82(this, b));
            getNotificationCenter().b(this, ws7.e5);
            this.O.addAll(getMediaDataController().n);
            ws7.e().k(ws7.l1, 512);
            getNotificationCenter().b(this, ws7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Y4(this.W, this.c0, o0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, ws7.e5);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        s0();
        t0();
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        this.d0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.d0) {
            this.d0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.S) {
                this.h.L(false);
                pm.i3(new x82(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vre vreVar = this.e;
            if (vreVar == null || !(vreVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            vre vreVar2 = this.e;
            vreVar2.setBackgroundColor(ave.v0(null, vreVar2.e.h ? ave.Z5 : ave.Y5, false));
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        byte b = 1;
        if (z && this.c0 != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.T = true;
            if (z2) {
                return;
            }
            if (this.b == null) {
                d92 d92Var = new d92(this, this, getParentActivity(), getResourceProvider(), ave.u0(ave.A6, getResourceProvider()));
                this.b = d92Var;
                d92Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                bwe.h(ave.X5, null, this.b);
                this.c.addView(this.b, g2i.e(-1, -2, 80));
                cf0 cf0Var = new cf0(getParentActivity(), getResourceProvider());
                this.d = cf0Var;
                cf0Var.setOnBackspace(new y82(this, b));
                this.c.addView(this.d, g2i.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            pm.i3(new ud((byte) 22), 200L);
        }
    }

    public final void p0(int i, boolean z, boolean z2) {
        if (this.c0 == i && this.a == z) {
            return;
        }
        this.a = z;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = ave.v0(null, z3 ? ave.Z5 : ave.Y5, false);
        vre vreVar = this.e;
        if (!z2) {
            bwe.h(z3 ? ave.Z5 : ave.Y5, null, vreVar);
        } else if (z3) {
            vreVar.b(v0, true);
        } else {
            vreVar.setBackgroundColorAnimatedReverse(v0);
        }
        this.c0 = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(false);
                return;
            } else {
                m0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43.f).setListener(new hz0(this, (byte) 24)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43.f).start();
            this.I.post(new x82(this, (byte) 2));
            LinkedHashMap linkedHashMap = this.L;
            if (linkedHashMap.isEmpty()) {
                this.b.O.clear();
                this.h.setText("");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList = this.O;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    s99.a((blb) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                p4a p4aVar = this.b.t0;
                if (p4aVar != null) {
                    p4aVar.f();
                }
                l0(false);
            }
        }
    }

    public final void q0(float f) {
        float a = o3i.a(f, 0.0f, 1.0f);
        ke keVar = this.c;
        if (keVar != null && this.w != null) {
            keVar.setTranslationY((1.0f - a) * keVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        s0();
        u0();
    }

    public final void r0() {
        vre vreVar = this.r;
        boolean z = vreVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            vreVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pn pnVar = (pn) linkedHashMap.remove(-1L);
            if (pnVar != null) {
                pnVar.setRemoved(new ay1(this, pnVar, (byte) 22));
            }
            j0(pnVar);
            this.b.w(-1L, true);
            l0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            vreVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                e92 e92Var = new e92(this);
                e92Var.cacheType = en.f();
                e92Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, e92Var);
                spannableString.setSpan(e92Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                l0(true);
                j0(e92Var);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void s0() {
        if (this.w == null || this.s == null) {
            return;
        }
        zn0 zn0Var = this.U;
        int round = Math.round((1.0f - (zn0Var != null ? zn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = pm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = pm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void t0() {
        if (this.c != null) {
            this.H.setColor(ave.u0(ave.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void u0() {
        if (this.I == null) {
            return;
        }
        zn0 zn0Var = this.U;
        int Y1 = pm.Y1(zn0Var != null ? zn0Var.e : 0.0f, pm.M(72.0f), pm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        pgf pgfVar = this.I;
        ut5 ut5Var = this.mSystemInsets;
        xh0.i(pgfVar, ut5Var.b, ut5Var.d, a.getCurrentActionBarHeight(), Y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
