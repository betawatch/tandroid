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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ha2 extends e implements zr7 {
    public final Paint E;
    public pfc F;
    public final ArrayList G;
    public final ArrayList H;
    public final LinkedHashMap I;
    public final ArrayList J;
    public final LinkedHashMap K;
    public final ArrayList L;
    public boolean M;
    public int N;
    public final int O;
    public boolean P;
    public boolean Q;
    public cn0 R;
    public final TLRPC.ChatFull S;
    public final long T;
    public int U;
    public int V;
    public TLRPC.Chat W;
    public TL_stories.TL_premium_boostsStatus X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean a0;
    public fa2 b;
    public final z92 b0;
    public gd c;
    public ge0 d;
    public tqb e;
    public frb f;
    public ea2 h;
    public tsa n;
    public tqb r;
    public lgc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ha2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().l4.c2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new z92(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(om omVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(omVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            om[] omVarArr = (om[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), om.class);
            for (om omVar2 : omVarArr) {
                omVar2.setAnimateChanges();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (d0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03cc A[EDGE_INSN: B:54:0x03cc->B:55:0x03cc BREAK  A[LOOP:1: B:42:0x0337->B:53:0x0337], SYNTHETIC] */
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
        ArrayList<TLRPC.Reaction> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(of6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        final byte b2 = 0;
        pfc pfcVar = new pfc(this, new ba2(this, b2), null, null);
        this.F = pfcVar;
        pfcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        eu euVar = new eu(this, context);
        euVar.setFocusableInTouchMode(true);
        euVar.requestFocus();
        tqb tqbVar = new tqb(context);
        this.e = tqbVar;
        tqbVar.setHeight(56);
        tqb tqbVar2 = this.e;
        uub.h(tqbVar2.e.h ? wtb.f6 : wtb.e6, null, tqbVar2);
        this.e.setTypeface(ol.o());
        this.e.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
            public final /* synthetic */ ha2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tqb tqbVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                ha2 ha2Var = this.b;
                switch (b3) {
                    case 0:
                        if (ha2Var.e.e.h && (tqbVar3 = ha2Var.r) != null && tqbVar3.e.h) {
                            ha2Var.k0();
                        }
                        if (!ha2Var.e.e.h) {
                            z2 = ha2Var.a;
                            b4 = 1;
                        }
                        ha2Var.i0(b4, z2, true);
                        break;
                    case 1:
                        ha2Var.k0();
                        break;
                    default:
                        if (!ha2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ha2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = ha2Var.Y;
                                if (i4 < i5) {
                                    ha9.f(-ha2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            tqb tqbVar4 = ha2Var.r;
                            Boolean valueOf = (tqbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(tqbVar4.e.h);
                            ha2Var.s.setLoading(true);
                            ha2Var.N = ha2Var.Z;
                            yg7 messagesController = ha2Var.getMessagesController();
                            long j = ha2Var.T;
                            int i6 = ha2Var.Z;
                            ArrayList h0 = ha2Var.h0(false);
                            int i7 = ha2Var.V;
                            ha2Var.U = i7;
                            messagesController.S4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b4), new z92(ha2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        frb frbVar = new frb(12, this.resourceProvider, context);
        this.f = frbVar;
        ma6 textView = frbVar.getTextView();
        int i4 = wtb.B6;
        uub.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(of6.M0(2131746123, null));
        fj5 fj5Var = new fj5(context);
        fj5Var.setText(of6.M0(2131753744, null));
        uub.h(wtb.d6, null, fj5Var);
        fj5Var.setTextSize(15.0f);
        fj5Var.setTopMargin(14);
        b0(fj5Var, false);
        rtb resourceProvider = getResourceProvider();
        int i5 = this.O;
        ea2 ea2Var = new ea2(this, context, resourceProvider, i5);
        this.h = ea2Var;
        byte b3 = 3;
        ea2Var.setOnFocused(new z92(this, b3));
        b0(this.h, false);
        frb frbVar2 = new frb(12, this.resourceProvider, context);
        uub.X(frbVar2.getTextView(), i4, null);
        frbVar2.setText(ol.O2(of6.M0(2131746120, null), wtb.Xc, 0, new z92(this, (byte) 4), getResourceProvider()));
        b0(frbVar2, true);
        fj5 fj5Var2 = new fj5(context, this.resourceProvider);
        fj5Var2.setText(of6.M0(2131748410, null));
        b0(fj5Var2, false);
        this.n = new tsa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().l4.t3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        tsa tsaVar = this.n;
        int f = getMessagesController().l4.t3.f();
        ssa ssaVar = new ssa();
        ssaVar.a = 1;
        ssaVar.b = f;
        ssaVar.e = new bqa((byte) 4);
        tsaVar.d(i, ssaVar, new aa2(this, b3));
        b0(this.n, false);
        frb frbVar3 = new frb(12, this.resourceProvider, context);
        frbVar3.setTopPadding(12);
        frbVar3.setBottomPadding(16);
        frbVar3.setText(of6.M0(2131748409, null));
        b0(frbVar3, true);
        if (chatFull.paid_media_allowed) {
            tqb tqbVar3 = new tqb(context);
            this.r = tqbVar3;
            tqbVar3.f(of6.M0(2131752375, null), false, false);
            b0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    tqb tqbVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    ha2 ha2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (ha2Var.e.e.h && (tqbVar32 = ha2Var.r) != null && tqbVar32.e.h) {
                                ha2Var.k0();
                            }
                            if (!ha2Var.e.e.h) {
                                z2 = ha2Var.a;
                                b4 = 1;
                            }
                            ha2Var.i0(b4, z2, true);
                            break;
                        case 1:
                            ha2Var.k0();
                            break;
                        default:
                            if (!ha2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ha2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = ha2Var.Y;
                                    if (i42 < i52) {
                                        ha9.f(-ha2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                tqb tqbVar4 = ha2Var.r;
                                Boolean valueOf = (tqbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(tqbVar4.e.h);
                                ha2Var.s.setLoading(true);
                                ha2Var.N = ha2Var.Z;
                                yg7 messagesController = ha2Var.getMessagesController();
                                long j = ha2Var.T;
                                int i6 = ha2Var.Z;
                                ArrayList h0 = ha2Var.h0(false);
                                int i7 = ha2Var.V;
                                ha2Var.U = i7;
                                messagesController.S4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b4), new z92(ha2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            frb frbVar4 = new frb(12, this.resourceProvider, context);
            uub.X(frbVar4.getTextView(), i4, null);
            frbVar4.setTopPadding(12);
            frbVar4.setBottomPadding(70);
            frbVar4.setText(ol.Y3(of6.M0(2131752374, null), new z92(this, (byte) 5)));
            b0(frbVar4, true);
        } else {
            frbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        uub.s(this.x, wtb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, sye.e(-1, -1, ds7.D1));
        lgc lgcVar = new lgc(getResourceProvider(), context, true);
        this.s = lgcVar;
        lgcVar.f();
        lgc lgcVar2 = this.s;
        lgcVar2.getClass();
        lgcVar2.i(new SpannableStringBuilder(of6.M0(2131746102, null)), false, true);
        lgcVar2.m0 = new SpannableStringBuilder("l");
        mo2 mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
        mo2Var.n = 1;
        lgcVar2.m0.setSpan(mo2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
            public final /* synthetic */ ha2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tqb tqbVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                ha2 ha2Var = this.b;
                switch (b32) {
                    case 0:
                        if (ha2Var.e.e.h && (tqbVar32 = ha2Var.r) != null && tqbVar32.e.h) {
                            ha2Var.k0();
                        }
                        if (!ha2Var.e.e.h) {
                            z2 = ha2Var.a;
                            b42 = 1;
                        }
                        ha2Var.i0(b42, z2, true);
                        break;
                    case 1:
                        ha2Var.k0();
                        break;
                    default:
                        if (!ha2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ha2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = ha2Var.Y;
                                if (i42 < i52) {
                                    ha9.f(-ha2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            tqb tqbVar4 = ha2Var.r;
                            Boolean valueOf = (tqbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(tqbVar4.e.h);
                            ha2Var.s.setLoading(true);
                            ha2Var.N = ha2Var.Z;
                            yg7 messagesController = ha2Var.getMessagesController();
                            long j = ha2Var.T;
                            int i6 = ha2Var.Z;
                            ArrayList h0 = ha2Var.h0(false);
                            int i7 = ha2Var.V;
                            ha2Var.U = i7;
                            messagesController.S4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b42), new z92(ha2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        euVar.addView(this.F);
        euVar.addView(this.w, sye.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, sye.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        gd gdVar = new gd(this, context);
        this.c = gdVar;
        gdVar.setVisibility(4);
        euVar.addView(this.c, sye.e(-1, -2, 80));
        this.R = new cn0(0, new uu2(this), j63.f, 350L, false);
        m0();
        n0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
        ArrayList arrayList2 = this.L;
        ArrayList arrayList3 = this.J;
        LinkedHashMap linkedHashMap = this.I;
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
                ha9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            i0(0, this.a, false);
            z = true;
        } else {
            if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    i0(2, this.a, false);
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
                            ha9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        i0(2, this.a, false);
                        this.e.f(of6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            k0();
                        }
                        this.K.putAll(linkedHashMap);
                        this.M = this.a;
                        this.N = this.Z;
                        this.fragmentView = euVar;
                        return euVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(of6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    k0();
                }
                this.K.putAll(linkedHashMap);
                this.M = this.a;
                this.N = this.Z;
                this.fragmentView = euVar;
                return euVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
            int size3 = arrayList4.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size3) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    break;
                }
                TLRPC.Reaction reaction = arrayList4.get(i11);
                i11++;
                TLRPC.Reaction reaction2 = reaction;
                if (!(reaction2 instanceof TLRPC.TL_reactionEmoji)) {
                    spannableStringBuilder2 = spannableStringBuilder6;
                    if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = (TLRPC.TL_reactionCustomEmoji) reaction2;
                        fa2 fa2Var = this.b;
                        i3 = i11;
                        om e = ha9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (fa2Var != null) {
                            fa2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                    if (tL_availableReaction != null) {
                        ha9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
            i0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(of6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = euVar;
        return euVar;
    }

    public final boolean d0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.I.keySet().equals(this.K.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        final byte b2 = 0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.Y) {
            z2 = false;
        }
        if (this.M != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = of6.M0(2131743476, "UnsavedChanges");
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131746121, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(of6.M0(2131754201, "ApplyTheme"), new md(this) { // from class: y92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i) {
                    byte b3 = b2;
                    ha2 ha2Var = this.b;
                    switch (b3) {
                        case 0:
                            ha2Var.s.performClick();
                            break;
                        default:
                            ha2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(of6.M0(2131751363, null), new md(this) { // from class: y92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i) {
                    byte b3 = b;
                    ha2 ha2Var = this.b;
                    switch (b3) {
                        case 0:
                            ha2Var.s.performClick();
                            break;
                        default:
                            ha2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            qo5 qo5Var = this.parentLayout;
            if (qo5Var == null || qo5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public final void e0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = h0(true).size();
        this.Y = size;
        if (this.X.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            b41.b0(this).Q(R.raw.chats_infotip, 36, ol.T2(of6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.Y);
    }

    public final void f0() {
        if (this.P) {
            this.P = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            }
            ds7.e().k(ds7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean g0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        om[] omVarArr = (om[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, om.class);
        for (om omVar : omVarArr) {
            this.I.remove(Long.valueOf(omVar.documentId));
            this.J.remove(Long.valueOf(omVar.documentId));
            this.b.A(Long.valueOf(omVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.F;
    }

    public final ArrayList h0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.J;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.L;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji.document_id = l.longValue();
                        arrayList.add(tL_reactionCustomEmoji);
                        arrayList2.add(tL_reactionCustomEmoji);
                        break;
                    }
                    Object obj2 = arrayList4.get(i2);
                    i2++;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj2;
                    if (l.longValue() == tL_availableReaction.activate_animation.id) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji.emoticon = tL_availableReaction.reaction;
                        arrayList.add(tL_reactionEmoji);
                        break;
                    }
                }
            }
        }
        return z ? arrayList2 : arrayList;
    }

    public final void i0(int i, boolean z, boolean z2) {
        if (this.Z == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int w0 = wtb.w0(null, z3 ? wtb.f6 : wtb.e6, false);
        tqb tqbVar = this.e;
        if (!z2) {
            uub.h(z3 ? wtb.f6 : wtb.e6, null, tqbVar);
        } else if (z3) {
            tqbVar.b(w0, true);
        } else {
            tqbVar.setBackgroundColorAnimatedReverse(w0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            } else {
                f0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63.f).setListener(new z81((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63.f).start();
            this.F.post(new z92(this, b));
            LinkedHashMap linkedHashMap = this.I;
            if (linkedHashMap.isEmpty()) {
                this.b.L.clear();
                this.h.setText("");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                ArrayList arrayList = this.L;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    ha9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                w5a w5aVar = this.b.q0;
                if (w5aVar != null) {
                    w5aVar.f();
                }
                e0(false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(float f) {
        float a = yze.a(f, 0.0f, 1.0f);
        gd gdVar = this.c;
        if (gdVar != null && this.w != null) {
            gdVar.setTranslationY((1.0f - a) * gdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        tqb tqbVar = this.r;
        boolean z = tqbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            tqbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            om omVar = (om) linkedHashMap.remove(-1L);
            if (omVar != null) {
                omVar.setRemoved(new fz1(this, omVar, (byte) 21));
            }
            c0(omVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            tqbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ga2 ga2Var = new ga2(this);
                ga2Var.cacheType = dm.f();
                ga2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ga2Var);
                spannableString.setSpan(ga2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(ga2Var);
            } catch (Exception e) {
                ue4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        cn0 cn0Var = this.R;
        int round = Math.round((1.0f - (cn0Var != null ? cn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = ol.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = ol.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(wtb.v0(wtb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        if (this.F == null) {
            return;
        }
        cn0 cn0Var = this.R;
        int V1 = ol.V1(cn0Var != null ? cn0Var.e : 0.0f, ol.M(72.0f), ol.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        pfc pfcVar = this.F;
        eu5 eu5Var = this.mSystemInsets;
        ch0.i(pfcVar, eu5Var.b, eu5Var.d, a.getCurrentActionBarHeight(), V1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                f0();
                return false;
            }
        } else if (!d0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yg7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = oj7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().Z3(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new aa2(this, b));
            getNotificationCenter().b(this, ds7.Y4);
            this.L.addAll(getMediaDataController().n);
            ds7.e().k(ds7.j1, 512);
            getNotificationCenter().b(this, ds7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ol.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().S4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, ds7.Y4);
        getNotificationCenter().n(this, ds7.y1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        l0();
        m0();
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        this.a0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a0) {
            this.a0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.P) {
                this.h.L(false);
                ol.e3(new z92(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            tqb tqbVar = this.e;
            if (tqbVar == null || !(tqbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            tqb tqbVar2 = this.e;
            tqbVar2.setBackgroundColor(wtb.w0(null, tqbVar2.e.h ? wtb.f6 : wtb.e6, false));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        byte b = 1;
        if (z && this.Z != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.Q = true;
            if (z2) {
                return;
            }
            if (this.b == null) {
                fa2 fa2Var = new fa2(this, this, getParentActivity(), getResourceProvider(), wtb.v0(wtb.G6, getResourceProvider()));
                this.b = fa2Var;
                fa2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                uub.h(wtb.d6, null, this.b);
                this.c.addView(this.b, sye.e(-1, -2, 80));
                ge0 ge0Var = new ge0(getParentActivity(), getResourceProvider());
                this.d = ge0Var;
                ge0Var.setOnBackspace(new aa2(this, b));
                this.c.addView(this.d, sye.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            ol.e3(new rc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
