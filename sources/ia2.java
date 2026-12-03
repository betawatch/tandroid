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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ia2 extends e implements as7 {
    public final Paint E;
    public qfc F;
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
    public dn0 R;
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
    public ga2 b;
    public final aa2 b0;
    public hd c;
    public he0 d;
    public uqb e;
    public grb f;
    public fa2 h;
    public usa n;
    public uqb r;
    public mgc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public ia2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().n4.c2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new aa2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(pm pmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(pmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            pm[] pmVarArr = (pm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), pm.class);
            for (pm pmVar2 : pmVarArr) {
                pmVar2.setAnimateChanges();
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
        this.simpleActionBar.setTitle(qf6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        final byte b2 = 0;
        qfc qfcVar = new qfc(this, new ca2(this, b2), null, null);
        this.F = qfcVar;
        qfcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        fu fuVar = new fu(this, context);
        fuVar.setFocusableInTouchMode(true);
        fuVar.requestFocus();
        uqb uqbVar = new uqb(context);
        this.e = uqbVar;
        uqbVar.setHeight(56);
        uqb uqbVar2 = this.e;
        uub.h(uqbVar2.e.h ? wtb.f6 : wtb.e6, null, uqbVar2);
        this.e.setTypeface(pl.o());
        this.e.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: da2
            public final /* synthetic */ ia2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uqb uqbVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                ia2 ia2Var = this.b;
                switch (b3) {
                    case 0:
                        if (ia2Var.e.e.h && (uqbVar3 = ia2Var.r) != null && uqbVar3.e.h) {
                            ia2Var.k0();
                        }
                        if (!ia2Var.e.e.h) {
                            z2 = ia2Var.a;
                            b4 = 1;
                        }
                        ia2Var.i0(b4, z2, true);
                        break;
                    case 1:
                        ia2Var.k0();
                        break;
                    default:
                        if (!ia2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ia2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = ia2Var.Y;
                                if (i4 < i5) {
                                    ja9.f(-ia2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            uqb uqbVar4 = ia2Var.r;
                            Boolean valueOf = (uqbVar4 == null || !ia2Var.S.paid_media_allowed) ? null : Boolean.valueOf(uqbVar4.e.h);
                            ia2Var.s.setLoading(true);
                            ia2Var.N = ia2Var.Z;
                            ah7 messagesController = ia2Var.getMessagesController();
                            long j = ia2Var.T;
                            int i6 = ia2Var.Z;
                            ArrayList h0 = ia2Var.h0(false);
                            int i7 = ia2Var.V;
                            ia2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new ba2(ia2Var, b4), new aa2(ia2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.f = grbVar;
        oa6 textView = grbVar.getTextView();
        int i4 = wtb.B6;
        uub.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(qf6.M0(2131746123, null));
        hj5 hj5Var = new hj5(context);
        hj5Var.setText(qf6.M0(2131753744, null));
        uub.h(wtb.d6, null, hj5Var);
        hj5Var.setTextSize(15.0f);
        hj5Var.setTopMargin(14);
        b0(hj5Var, false);
        stb resourceProvider = getResourceProvider();
        int i5 = this.O;
        fa2 fa2Var = new fa2(this, context, resourceProvider, i5);
        this.h = fa2Var;
        byte b3 = 3;
        fa2Var.setOnFocused(new aa2(this, b3));
        b0(this.h, false);
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        uub.X(grbVar2.getTextView(), i4, null);
        grbVar2.setText(pl.P2(qf6.M0(2131746120, null), wtb.Xc, 0, new aa2(this, (byte) 4), getResourceProvider()));
        b0(grbVar2, true);
        hj5 hj5Var2 = new hj5(context, this.resourceProvider);
        hj5Var2.setText(qf6.M0(2131748410, null));
        b0(hj5Var2, false);
        this.n = new usa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().n4.t3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        usa usaVar = this.n;
        int f = getMessagesController().n4.t3.f();
        tsa tsaVar = new tsa();
        tsaVar.a = 1;
        tsaVar.b = f;
        tsaVar.e = new cqa((byte) 4);
        usaVar.d(i, tsaVar, new ba2(this, b3));
        b0(this.n, false);
        grb grbVar3 = new grb(12, this.resourceProvider, context);
        grbVar3.setTopPadding(12);
        grbVar3.setBottomPadding(16);
        grbVar3.setText(qf6.M0(2131748409, null));
        b0(grbVar3, true);
        if (chatFull.paid_media_allowed) {
            uqb uqbVar3 = new uqb(context);
            this.r = uqbVar3;
            uqbVar3.f(qf6.M0(2131752375, null), false, false);
            b0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: da2
                public final /* synthetic */ ia2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    uqb uqbVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    ia2 ia2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (ia2Var.e.e.h && (uqbVar32 = ia2Var.r) != null && uqbVar32.e.h) {
                                ia2Var.k0();
                            }
                            if (!ia2Var.e.e.h) {
                                z2 = ia2Var.a;
                                b4 = 1;
                            }
                            ia2Var.i0(b4, z2, true);
                            break;
                        case 1:
                            ia2Var.k0();
                            break;
                        default:
                            if (!ia2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ia2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = ia2Var.Y;
                                    if (i42 < i52) {
                                        ja9.f(-ia2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                uqb uqbVar4 = ia2Var.r;
                                Boolean valueOf = (uqbVar4 == null || !ia2Var.S.paid_media_allowed) ? null : Boolean.valueOf(uqbVar4.e.h);
                                ia2Var.s.setLoading(true);
                                ia2Var.N = ia2Var.Z;
                                ah7 messagesController = ia2Var.getMessagesController();
                                long j = ia2Var.T;
                                int i6 = ia2Var.Z;
                                ArrayList h0 = ia2Var.h0(false);
                                int i7 = ia2Var.V;
                                ia2Var.U = i7;
                                messagesController.U4(j, i6, h0, i7, valueOf, new ba2(ia2Var, b4), new aa2(ia2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            grb grbVar4 = new grb(12, this.resourceProvider, context);
            uub.X(grbVar4.getTextView(), i4, null);
            grbVar4.setTopPadding(12);
            grbVar4.setBottomPadding(70);
            grbVar4.setText(pl.Z3(qf6.M0(2131752374, null), new aa2(this, (byte) 5)));
            b0(grbVar4, true);
        } else {
            grbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        uub.s(this.x, wtb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, sye.e(-1, -1, es7.D1));
        mgc mgcVar = new mgc(getResourceProvider(), context, true);
        this.s = mgcVar;
        mgcVar.f();
        mgc mgcVar2 = this.s;
        mgcVar2.getClass();
        mgcVar2.i(new SpannableStringBuilder(qf6.M0(2131746102, null)), false, true);
        mgcVar2.m0 = new SpannableStringBuilder("l");
        no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
        no2Var.n = 1;
        mgcVar2.m0.setSpan(no2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: da2
            public final /* synthetic */ ia2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uqb uqbVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                ia2 ia2Var = this.b;
                switch (b32) {
                    case 0:
                        if (ia2Var.e.e.h && (uqbVar32 = ia2Var.r) != null && uqbVar32.e.h) {
                            ia2Var.k0();
                        }
                        if (!ia2Var.e.e.h) {
                            z2 = ia2Var.a;
                            b42 = 1;
                        }
                        ia2Var.i0(b42, z2, true);
                        break;
                    case 1:
                        ia2Var.k0();
                        break;
                    default:
                        if (!ia2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ia2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = ia2Var.Y;
                                if (i42 < i52) {
                                    ja9.f(-ia2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            uqb uqbVar4 = ia2Var.r;
                            Boolean valueOf = (uqbVar4 == null || !ia2Var.S.paid_media_allowed) ? null : Boolean.valueOf(uqbVar4.e.h);
                            ia2Var.s.setLoading(true);
                            ia2Var.N = ia2Var.Z;
                            ah7 messagesController = ia2Var.getMessagesController();
                            long j = ia2Var.T;
                            int i6 = ia2Var.Z;
                            ArrayList h0 = ia2Var.h0(false);
                            int i7 = ia2Var.V;
                            ia2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new ba2(ia2Var, b42), new aa2(ia2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        fuVar.addView(this.F);
        fuVar.addView(this.w, sye.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, sye.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        hd hdVar = new hd(this, context);
        this.c = hdVar;
        hdVar.setVisibility(4);
        fuVar.addView(this.c, sye.e(-1, -2, 80));
        this.R = new dn0(0, new vu2(this), k63.f, 350L, false);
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
                ja9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                            ja9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        this.e.f(qf6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            k0();
                        }
                        this.K.putAll(linkedHashMap);
                        this.M = this.a;
                        this.N = this.Z;
                        this.fragmentView = fuVar;
                        return fuVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(qf6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    k0();
                }
                this.K.putAll(linkedHashMap);
                this.M = this.a;
                this.N = this.Z;
                this.fragmentView = fuVar;
                return fuVar;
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
                        ga2 ga2Var = this.b;
                        i3 = i11;
                        pm e = ja9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (ga2Var != null) {
                            ga2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                        ja9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(qf6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = fuVar;
        return fuVar;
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
            String M0 = qf6.M0(2131743474, "UnsavedChanges");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131746121, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(qf6.M0(2131754201, "ApplyTheme"), new nd(this) { // from class: z92
                public final /* synthetic */ ia2 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b3 = b2;
                    ia2 ia2Var = this.b;
                    switch (b3) {
                        case 0:
                            ia2Var.s.performClick();
                            break;
                        default:
                            ia2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(qf6.M0(2131751363, null), new nd(this) { // from class: z92
                public final /* synthetic */ ia2 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b3 = b;
                    ia2 ia2Var = this.b;
                    switch (b3) {
                        case 0:
                            ia2Var.s.performClick();
                            break;
                        default:
                            ia2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            so5 so5Var = this.parentLayout;
            if (so5Var == null || so5Var.getLastFragment() != this) {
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
            c41.b0(this).Q(R.raw.chats_infotip, 36, pl.U2(qf6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            es7.e().k(es7.j1, 512);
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
        pm[] pmVarArr = (pm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, pm.class);
        for (pm pmVar : pmVarArr) {
            this.I.remove(Long.valueOf(pmVar.documentId));
            this.J.remove(Long.valueOf(pmVar.documentId));
            this.b.A(Long.valueOf(pmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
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
        uqb uqbVar = this.e;
        if (!z2) {
            uub.h(z3 ? wtb.f6 : wtb.e6, null, uqbVar);
        } else if (z3) {
            uqbVar.b(w0, true);
        } else {
            uqbVar.setBackgroundColorAnimatedReverse(w0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(k63.f).setListener(new a91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(k63.f).start();
            this.F.post(new aa2(this, b));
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
                    ja9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                x5a x5aVar = this.b.q0;
                if (x5aVar != null) {
                    x5aVar.f();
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
        hd hdVar = this.c;
        if (hdVar != null && this.w != null) {
            hdVar.setTranslationY((1.0f - a) * hdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        uqb uqbVar = this.r;
        boolean z = uqbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            uqbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pm pmVar = (pm) linkedHashMap.remove(-1L);
            if (pmVar != null) {
                pmVar.setRemoved(new gz1(this, pmVar, (byte) 21));
            }
            c0(pmVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            uqbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ha2 ha2Var = new ha2(this);
                ha2Var.cacheType = em.f();
                ha2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ha2Var);
                spannableString.setSpan(ha2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(ha2Var);
            } catch (Exception e) {
                ve4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        dn0 dn0Var = this.R;
        int round = Math.round((1.0f - (dn0Var != null ? dn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = pl.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = pl.M(13.0f) + round;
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
        dn0 dn0Var = this.R;
        int W1 = pl.W1(dn0Var != null ? dn0Var.e : 0.0f, pl.M(72.0f), pl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        qfc qfcVar = this.F;
        gu5 gu5Var = this.mSystemInsets;
        dh0.i(qfcVar, gu5Var.b, gu5Var.d, a.getCurrentActionBarHeight(), W1);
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
        ah7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = pj7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ba2(this, b));
            getNotificationCenter().b(this, es7.Y4);
            this.L.addAll(getMediaDataController().n);
            es7.e().k(es7.j1, 512);
            getNotificationCenter().b(this, es7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, es7.Y4);
        getNotificationCenter().n(this, es7.y1);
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
                pl.f3(new aa2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            uqb uqbVar = this.e;
            if (uqbVar == null || !(uqbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            uqb uqbVar2 = this.e;
            uqbVar2.setBackgroundColor(wtb.w0(null, uqbVar2.e.h ? wtb.f6 : wtb.e6, false));
        } catch (Exception e) {
            ve4.g(e, true);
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
                ga2 ga2Var = new ga2(this, this, getParentActivity(), getResourceProvider(), wtb.v0(wtb.G6, getResourceProvider()));
                this.b = ga2Var;
                ga2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                uub.h(wtb.d6, null, this.b);
                this.c.addView(this.b, sye.e(-1, -2, 80));
                he0 he0Var = new he0(getParentActivity(), getResourceProvider());
                this.d = he0Var;
                he0Var.setOnBackspace(new ba2(this, b));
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
            pl.f3(new sc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
