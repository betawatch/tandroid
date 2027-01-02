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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m82 extends e implements fq7 {
    public final Paint H;
    public ogf I;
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
    public wn0 U;
    public final nlb V;
    public final long W;
    public int X;
    public int Y;
    public jlb Z;
    public boolean a;
    public usd a0;
    public dd0 b;
    public int b0;
    public ke c;
    public int c0;
    public bf0 d;
    public boolean d0;
    public ase e;
    public final g82 e0;
    public mse f;
    public l82 h;
    public lla n;
    public ase r;
    public lhf s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public m82(long j, nlb nlbVar) {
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
        this.e0 = new g82(this, (byte) 1);
        this.W = j;
        this.V = nlbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (j0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03d0 A[EDGE_INSN: B:54:0x03d0->B:55:0x03d0 BREAK  A[LOOP:1: B:42:0x033b->B:53:0x033b], SYNTHETIC] */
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
        ArrayList<zpc> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        dsb dsbVar = null;
        this.simpleActionBar.setTitle(md6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        ogf ogfVar = new ogf(this, new i82(this, b2), null, null);
        this.I = ogfVar;
        ogfVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        ey9 ey9Var = new ey9(this, context);
        ey9Var.setFocusableInTouchMode(true);
        ey9Var.requestFocus();
        ase aseVar = new ase(context);
        this.e = aseVar;
        aseVar.setHeight(56);
        ase aseVar2 = this.e;
        fwe.h(aseVar2.e.h ? eve.Z5 : eve.Y5, null, aseVar2);
        this.e.setTypeface(pm.o());
        this.e.d(eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: j82
            public final /* synthetic */ m82 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ase aseVar3;
                byte b3 = b2;
                byte b4 = 2;
                boolean z2 = false;
                m82 m82Var = this.b;
                switch (b3) {
                    case 0:
                        if (m82Var.e.e.h && (aseVar3 = m82Var.r) != null && aseVar3.e.h) {
                            m82Var.s0();
                        }
                        if (!m82Var.e.e.h) {
                            z2 = m82Var.a;
                            b4 = 1;
                        }
                        m82Var.p0(b4, z2, true);
                        break;
                    case 1:
                        m82Var.s0();
                        break;
                    default:
                        if (!m82Var.s.U) {
                            usd usdVar = m82Var.a0;
                            if (usdVar != null) {
                                int i4 = usdVar.level;
                                int i5 = m82Var.b0;
                                if (i4 < i5) {
                                    w7i.f(-m82Var.W, i5, usdVar);
                                    break;
                                }
                            }
                            ase aseVar4 = m82Var.r;
                            Boolean valueOf = (aseVar4 == null || !m82Var.V.paid_media_allowed) ? null : Boolean.valueOf(aseVar4.e.h);
                            m82Var.s.setLoading(true);
                            m82Var.Q = m82Var.c0;
                            rd7 messagesController = m82Var.getMessagesController();
                            long j = m82Var.W;
                            int i6 = m82Var.c0;
                            ArrayList n0 = m82Var.n0(false);
                            int i7 = m82Var.Y;
                            m82Var.X = i7;
                            messagesController.Y4(j, i6, n0, i7, valueOf, new h82(m82Var, b4), new g82(m82Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        mse mseVar = new mse(12, this.resourceProvider, context);
        this.f = mseVar;
        x76 textView = mseVar.getTextView();
        int i4 = eve.v6;
        fwe.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(md6.M0(2131745940, null));
        bh5 bh5Var = new bh5(context);
        bh5Var.setText(md6.M0(2131753713, null));
        fwe.h(eve.X5, null, bh5Var);
        bh5Var.setTextSize(15.0f);
        bh5Var.setTopMargin(14);
        h0(bh5Var, false);
        ave resourceProvider = getResourceProvider();
        int i5 = this.R;
        l82 l82Var = new l82(this, context, resourceProvider, i5);
        this.h = l82Var;
        l82Var.setOnFocused(new g82(this, (byte) 4));
        h0(this.h, false);
        mse mseVar2 = new mse(12, this.resourceProvider, context);
        fwe.X(mseVar2.getTextView(), i4, null);
        mseVar2.setText(pm.S2(md6.M0(2131745937, null), eve.Rc, 0, new g82(this, (byte) 5), getResourceProvider()));
        h0(mseVar2, true);
        bh5 bh5Var2 = new bh5(context, this.resourceProvider);
        bh5Var2.setText(md6.M0(2131748273, null));
        h0(bh5Var2, false);
        this.n = new lla(context, this.resourceProvider);
        nlb nlbVar = this.V;
        if (!(nlbVar instanceof rmb) ? (nlbVar.flags2 & TLObject.FLAG_13) != 0 : (nlbVar.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.B3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = nlbVar.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        lla llaVar = this.n;
        int f = getMessagesController().r4.B3.f();
        kla klaVar = new kla();
        klaVar.a = 1;
        klaVar.b = f;
        klaVar.e = new d7a((byte) 15);
        llaVar.d(i, klaVar, new h82(this, (byte) 3));
        h0(this.n, false);
        mse mseVar3 = new mse(12, this.resourceProvider, context);
        mseVar3.setTopPadding(12);
        mseVar3.setBottomPadding(16);
        mseVar3.setText(md6.M0(2131748272, null));
        h0(mseVar3, true);
        if (nlbVar.paid_media_allowed) {
            ase aseVar3 = new ase(context);
            this.r = aseVar3;
            aseVar3.f(md6.M0(2131752342, null), false, false);
            h0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: j82
                public final /* synthetic */ m82 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ase aseVar32;
                    byte b3 = b;
                    byte b4 = 2;
                    boolean z2 = false;
                    m82 m82Var = this.b;
                    switch (b3) {
                        case 0:
                            if (m82Var.e.e.h && (aseVar32 = m82Var.r) != null && aseVar32.e.h) {
                                m82Var.s0();
                            }
                            if (!m82Var.e.e.h) {
                                z2 = m82Var.a;
                                b4 = 1;
                            }
                            m82Var.p0(b4, z2, true);
                            break;
                        case 1:
                            m82Var.s0();
                            break;
                        default:
                            if (!m82Var.s.U) {
                                usd usdVar = m82Var.a0;
                                if (usdVar != null) {
                                    int i42 = usdVar.level;
                                    int i52 = m82Var.b0;
                                    if (i42 < i52) {
                                        w7i.f(-m82Var.W, i52, usdVar);
                                        break;
                                    }
                                }
                                ase aseVar4 = m82Var.r;
                                Boolean valueOf = (aseVar4 == null || !m82Var.V.paid_media_allowed) ? null : Boolean.valueOf(aseVar4.e.h);
                                m82Var.s.setLoading(true);
                                m82Var.Q = m82Var.c0;
                                rd7 messagesController = m82Var.getMessagesController();
                                long j = m82Var.W;
                                int i6 = m82Var.c0;
                                ArrayList n0 = m82Var.n0(false);
                                int i7 = m82Var.Y;
                                m82Var.X = i7;
                                messagesController.Y4(j, i6, n0, i7, valueOf, new h82(m82Var, b4), new g82(m82Var, (byte) 3));
                                break;
                            }
                            break;
                    }
                }
            });
            mse mseVar4 = new mse(12, this.resourceProvider, context);
            fwe.X(mseVar4.getTextView(), i4, null);
            mseVar4.setTopPadding(12);
            mseVar4.setBottomPadding(70);
            mseVar4.setText(pm.d4(md6.M0(2131752341, null), new g82(this, (byte) 6)));
            h0(mseVar4, true);
        } else {
            mseVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        fwe.s(this.x, eve.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, f2i.e(-1, -1, jq7.D1));
        lhf lhfVar = new lhf(getResourceProvider(), context, true);
        this.s = lhfVar;
        lhfVar.f();
        lhf lhfVar2 = this.s;
        lhfVar2.getClass();
        lhfVar2.i(new SpannableStringBuilder(md6.M0(2131745919, null)), false, true);
        lhfVar2.p0 = new SpannableStringBuilder("l");
        jm2 jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
        jm2Var.n = 1;
        lhfVar2.p0.setSpan(jm2Var, 0, 1, 33);
        final byte b3 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: j82
            public final /* synthetic */ m82 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ase aseVar32;
                byte b32 = b3;
                byte b4 = 2;
                boolean z2 = false;
                m82 m82Var = this.b;
                switch (b32) {
                    case 0:
                        if (m82Var.e.e.h && (aseVar32 = m82Var.r) != null && aseVar32.e.h) {
                            m82Var.s0();
                        }
                        if (!m82Var.e.e.h) {
                            z2 = m82Var.a;
                            b4 = 1;
                        }
                        m82Var.p0(b4, z2, true);
                        break;
                    case 1:
                        m82Var.s0();
                        break;
                    default:
                        if (!m82Var.s.U) {
                            usd usdVar = m82Var.a0;
                            if (usdVar != null) {
                                int i42 = usdVar.level;
                                int i52 = m82Var.b0;
                                if (i42 < i52) {
                                    w7i.f(-m82Var.W, i52, usdVar);
                                    break;
                                }
                            }
                            ase aseVar4 = m82Var.r;
                            Boolean valueOf = (aseVar4 == null || !m82Var.V.paid_media_allowed) ? null : Boolean.valueOf(aseVar4.e.h);
                            m82Var.s.setLoading(true);
                            m82Var.Q = m82Var.c0;
                            rd7 messagesController = m82Var.getMessagesController();
                            long j = m82Var.W;
                            int i6 = m82Var.c0;
                            ArrayList n0 = m82Var.n0(false);
                            int i7 = m82Var.Y;
                            m82Var.X = i7;
                            messagesController.Y4(j, i6, n0, i7, valueOf, new h82(m82Var, b4), new g82(m82Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        ey9Var.addView(this.I);
        ey9Var.addView(this.w, f2i.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, f2i.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        t0();
        ke keVar = new ke(this, context);
        this.c = keVar;
        keVar.setVisibility(4);
        ey9Var.addView(this.c, f2i.e(-1, -2, 80));
        this.U = new wn0(0, new mm9((Object) this, (byte) 23), q33.f, 350L, false);
        u0();
        v0();
        fob fobVar = nlbVar.available_reactions;
        boolean z2 = fobVar instanceof gob;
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
                w7i.a((tfb) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
            if (!(fobVar instanceof iob)) {
                boolean z3 = fobVar instanceof hob;
                if (z3 && nlbVar.paid_media_allowed && nlbVar.paid_reactions_available) {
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
                            w7i.a((tfb) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        this.e.f(md6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (nlbVar.paid_media_allowed && nlbVar.paid_reactions_available) {
                            s0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = ey9Var;
                        return ey9Var;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(md6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (nlbVar.paid_media_allowed) {
                    s0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = ey9Var;
                return ey9Var;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<zpc> arrayList4 = ((iob) fobVar).reactions;
            int size3 = arrayList4.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    break;
                }
                zpc zpcVar = arrayList4.get(i11);
                i11++;
                zpc zpcVar2 = zpcVar;
                if (!(zpcVar2 instanceof eqc)) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    if (zpcVar2 instanceof dqc) {
                        dqc dqcVar = (dqc) zpcVar2;
                        dd0 dd0Var = this.b;
                        i3 = i11;
                        pn e = w7i.e(dsbVar, Long.valueOf(dqcVar.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(dqcVar.document_id), e);
                        arrayList3.add(Long.valueOf(dqcVar.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (dd0Var != null) {
                            dd0Var.w(Long.valueOf(dqcVar.document_id), false);
                        }
                        i10++;
                        if (i10 < i5) {
                            break;
                        }
                        i11 = i3;
                        arrayList4 = arrayList;
                        dsbVar = null;
                        spannableStringBuilder6 = spannableStringBuilder2;
                    }
                } else {
                    tfb tfbVar = (tfb) getMediaDataController().r.get(((eqc) zpcVar2).emoticon);
                    if (tfbVar != null) {
                        w7i.a(tfbVar, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(md6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (nlbVar.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = ey9Var;
        return ey9Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            hm5 hm5Var = this.parentLayout;
            if (hm5Var == null || hm5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.I;
    }

    public final void h0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    public final void i0(pn pnVar) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        usd usdVar = this.a0;
        final byte b2 = 0;
        if (usdVar != null && usdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = md6.M0(2131743186, "UnsavedChanges");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131745938, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(md6.M0(2131754169, "ApplyTheme"), new te(this) { // from class: f82
                public final /* synthetic */ m82 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b3 = b;
                    m82 m82Var = this.b;
                    switch (b3) {
                        case 0:
                            m82Var.finishFragment();
                            break;
                        default:
                            m82Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(md6.M0(2131751329, null), new te(this) { // from class: f82
                public final /* synthetic */ m82 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b3 = b2;
                    m82 m82Var = this.b;
                    switch (b3) {
                        case 0:
                            m82Var.finishFragment();
                            break;
                        default:
                            m82Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void k0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = n0(true).size();
        this.b0 = size;
        if (this.a0.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            d41.b0(this).Q(R.raw.chats_infotip, 36, pm.X2(md6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.b0);
    }

    public final void l0() {
        if (this.S) {
            this.S = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            }
            jq7.e().k(jq7.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean m0() {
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
        k0(false);
        return true;
    }

    public final ArrayList n0(boolean z) {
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
                        dqc dqcVar = new dqc();
                        dqcVar.document_id = l.longValue();
                        arrayList.add(dqcVar);
                        arrayList2.add(dqcVar);
                        break;
                    }
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    tfb tfbVar = (tfb) obj2;
                    if (l.longValue() == tfbVar.activate_animation.id) {
                        eqc eqcVar = new eqc();
                        eqcVar.emoticon = tfbVar.reaction;
                        arrayList.add(eqcVar);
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
                l0();
                return false;
            }
        } else if (!j0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rd7 messagesController = getMessagesController();
        long j = this.W;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            jlb S = hg7.c0(this.currentAccount).S(j);
            this.Z = S;
            if (S != null) {
                getMessagesController().f4(true, this.Z);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().B(-j, new h82(this, b));
            getNotificationCenter().b(this, jq7.e5);
            this.O.addAll(getMediaDataController().n);
            jq7.e().k(jq7.l1, 512);
            getNotificationCenter().b(this, jq7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Y4(this.W, this.c0, n0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, jq7.e5);
        getNotificationCenter().n(this, jq7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        t0();
        u0();
        v0();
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
                pm.i3(new g82(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ase aseVar = this.e;
            if (aseVar == null || !(aseVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            ase aseVar2 = this.e;
            aseVar2.setBackgroundColor(eve.v0(null, aseVar2.e.h ? eve.Z5 : eve.Y5, false));
        } catch (Exception e) {
            xc4.g(e, true);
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
                dd0 dd0Var = new dd0(this, this, getParentActivity(), getResourceProvider(), eve.u0(eve.A6, getResourceProvider()));
                this.b = dd0Var;
                dd0Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                fwe.h(eve.X5, null, this.b);
                this.c.addView(this.b, f2i.e(-1, -2, 80));
                bf0 bf0Var = new bf0(getParentActivity(), getResourceProvider());
                this.d = bf0Var;
                bf0Var.setOnBackspace(new h82(this, b));
                this.c.addView(this.d, f2i.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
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
        int v0 = eve.v0(null, z3 ? eve.Z5 : eve.Y5, false);
        ase aseVar = this.e;
        if (!z2) {
            fwe.h(z3 ? eve.Z5 : eve.Y5, null, aseVar);
        } else if (z3) {
            aseVar.b(v0, true);
        } else {
            aseVar.setBackgroundColorAnimatedReverse(v0);
        }
        this.c0 = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(false);
                return;
            } else {
                l0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33.f).setListener(new cz0(this, (byte) 24)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(q33.f).start();
            this.I.post(new g82(this, (byte) 2));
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
                    w7i.a((tfb) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                xc xcVar = this.b.t0;
                if (xcVar != null) {
                    xcVar.f();
                }
                k0(false);
            }
        }
    }

    public final void r0(float f) {
        float a = s3i.a(f, 0.0f, 1.0f);
        ke keVar = this.c;
        if (keVar != null && this.w != null) {
            keVar.setTranslationY((1.0f - a) * keVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        ase aseVar = this.r;
        boolean z = aseVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            aseVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pn pnVar = (pn) linkedHashMap.remove(-1L);
            if (pnVar != null) {
                pnVar.setRemoved(new nx1(this, pnVar, (byte) 22));
            }
            i0(pnVar);
            this.b.w(-1L, true);
            k0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            aseVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                m47 m47Var = new m47(this);
                m47Var.cacheType = en.f();
                m47Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, m47Var);
                spannableString.setSpan(m47Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                k0(true);
                i0(m47Var);
            } catch (Exception e) {
                xc4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        if (this.w == null || this.s == null) {
            return;
        }
        wn0 wn0Var = this.U;
        int round = Math.round((1.0f - (wn0Var != null ? wn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = pm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = pm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(eve.u0(eve.X5, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (this.I == null) {
            return;
        }
        wn0 wn0Var = this.U;
        int Y1 = pm.Y1(wn0Var != null ? wn0Var.e : 0.0f, pm.M(72.0f), pm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        ogf ogfVar = this.I;
        wr5 wr5Var = this.mSystemInsets;
        wh0.i(ogfVar, wr5Var.b, wr5Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
