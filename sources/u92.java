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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u92 extends e implements kr7 {
    public final Paint E;
    public vec F;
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
    public qm0 R;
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
    public s92 b;
    public final m92 b0;
    public yc c;
    public td0 d;
    public bqb e;
    public nqb f;
    public r92 h;
    public bsa n;
    public bqb r;
    public rfc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public u92(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().l4.b2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new m92(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(gm gmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(gmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            gm[] gmVarArr = (gm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), gm.class);
            for (gm gmVar2 : gmVarArr) {
                gmVar2.setAnimateChanges();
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03f7 A[EDGE_INSN: B:54:0x03f7->B:55:0x03f7 BREAK  A[LOOP:1: B:42:0x0353->B:53:0x0353], SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        LinkedHashMap linkedHashMap;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        ArrayList arrayList;
        int i3;
        ArrayList<TLRPC.Reaction> arrayList2;
        LinkedHashMap linkedHashMap2;
        SpannableStringBuilder spannableStringBuilder3;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(ue6.M0(2131746104, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 23));
        final byte b = 0;
        vec vecVar = new vec(this, new o92(this, b), null, null);
        this.F = vecVar;
        vecVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        rt rtVar = new rt(this, context);
        rtVar.setFocusableInTouchMode(true);
        rtVar.requestFocus();
        bqb bqbVar = new bqb(context);
        this.e = bqbVar;
        bqbVar.setHeight(56);
        bqb bqbVar2 = this.e;
        cub.h(bqbVar2.e.h ? etb.f6 : etb.e6, null, bqbVar2);
        this.e.setTypeface(gl.o());
        this.e.d(etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: p92
            public final /* synthetic */ u92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bqb bqbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                u92 u92Var = this.b;
                switch (b2) {
                    case 0:
                        if (u92Var.e.e.h && (bqbVar3 = u92Var.r) != null && bqbVar3.e.h) {
                            u92Var.k0();
                        }
                        if (!u92Var.e.e.h) {
                            z2 = u92Var.a;
                            b3 = 1;
                        }
                        u92Var.i0(b3, z2, true);
                        break;
                    case 1:
                        u92Var.k0();
                        break;
                    default:
                        if (!u92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = u92Var.Y;
                                if (i4 < i5) {
                                    r99.f(-u92Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            bqb bqbVar4 = u92Var.r;
                            Boolean valueOf = (bqbVar4 == null || !u92Var.S.paid_media_allowed) ? null : Boolean.valueOf(bqbVar4.e.h);
                            u92Var.s.setLoading(true);
                            u92Var.N = u92Var.Z;
                            fg7 messagesController = u92Var.getMessagesController();
                            long j = u92Var.T;
                            int i6 = u92Var.Z;
                            ArrayList h0 = u92Var.h0(false);
                            int i7 = u92Var.V;
                            u92Var.U = i7;
                            messagesController.T4(j, i6, h0, i7, valueOf, new n92(u92Var, b3), new m92(u92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        nqb nqbVar = new nqb(12, this.resourceProvider, context);
        this.f = nqbVar;
        t96 textView = nqbVar.getTextView();
        int i4 = etb.B6;
        cub.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(ue6.M0(2131746126, null));
        li5 li5Var = new li5(context);
        li5Var.setText(ue6.M0(2131753744, null));
        cub.h(etb.d6, null, li5Var);
        li5Var.setTextSize(15.0f);
        li5Var.setTopMargin(14);
        b0(li5Var, false);
        atb resourceProvider = getResourceProvider();
        int i5 = this.O;
        r92 r92Var = new r92(this, context, resourceProvider, i5);
        this.h = r92Var;
        byte b2 = 3;
        r92Var.setOnFocused(new m92(this, b2));
        b0(this.h, false);
        nqb nqbVar2 = new nqb(12, this.resourceProvider, context);
        cub.X(nqbVar2.getTextView(), i4, null);
        nqbVar2.setText(gl.O2(ue6.M0(2131746123, null), etb.Xc, 0, new m92(this, (byte) 4), getResourceProvider()));
        b0(nqbVar2, true);
        li5 li5Var2 = new li5(context, this.resourceProvider);
        li5Var2.setText(ue6.M0(2131748413, null));
        b0(li5Var2, false);
        this.n = new bsa(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().l4.s3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        bsa bsaVar = this.n;
        int f = getMessagesController().l4.s3.f();
        asa asaVar = new asa();
        asaVar.a = 1;
        asaVar.b = f;
        byte b3 = 5;
        asaVar.e = new wka((byte) 5);
        bsaVar.d(i, asaVar, new n92(this, b2));
        b0(this.n, false);
        nqb nqbVar3 = new nqb(12, this.resourceProvider, context);
        nqbVar3.setTopPadding(12);
        nqbVar3.setBottomPadding(16);
        nqbVar3.setText(ue6.M0(2131748412, null));
        b0(nqbVar3, true);
        if (chatFull.paid_media_allowed) {
            bqb bqbVar3 = new bqb(context);
            this.r = bqbVar3;
            bqbVar3.f(ue6.M0(2131752375, null), false, false);
            b0(this.r, false);
            final byte b4 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: p92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    bqb bqbVar32;
                    byte b22 = b4;
                    boolean z2 = false;
                    byte b32 = 2;
                    u92 u92Var = this.b;
                    switch (b22) {
                        case 0:
                            if (u92Var.e.e.h && (bqbVar32 = u92Var.r) != null && bqbVar32.e.h) {
                                u92Var.k0();
                            }
                            if (!u92Var.e.e.h) {
                                z2 = u92Var.a;
                                b32 = 1;
                            }
                            u92Var.i0(b32, z2, true);
                            break;
                        case 1:
                            u92Var.k0();
                            break;
                        default:
                            if (!u92Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u92Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = u92Var.Y;
                                    if (i42 < i52) {
                                        r99.f(-u92Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                bqb bqbVar4 = u92Var.r;
                                Boolean valueOf = (bqbVar4 == null || !u92Var.S.paid_media_allowed) ? null : Boolean.valueOf(bqbVar4.e.h);
                                u92Var.s.setLoading(true);
                                u92Var.N = u92Var.Z;
                                fg7 messagesController = u92Var.getMessagesController();
                                long j = u92Var.T;
                                int i6 = u92Var.Z;
                                ArrayList h0 = u92Var.h0(false);
                                int i7 = u92Var.V;
                                u92Var.U = i7;
                                messagesController.T4(j, i6, h0, i7, valueOf, new n92(u92Var, b32), new m92(u92Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            nqb nqbVar4 = new nqb(12, this.resourceProvider, context);
            cub.X(nqbVar4.getTextView(), i4, null);
            nqbVar4.setTopPadding(12);
            nqbVar4.setBottomPadding(70);
            nqbVar4.setText(gl.Y3(ue6.M0(2131752374, null), new m92(this, b3)));
            b0(nqbVar4, true);
        } else {
            nqbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        cub.s(this.x, etb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, vxe.e(-1, -1, or7.D1));
        rfc rfcVar = new rfc(getResourceProvider(), context, true);
        this.s = rfcVar;
        rfcVar.f();
        rfc rfcVar2 = this.s;
        rfcVar2.getClass();
        rfcVar2.i(new SpannableStringBuilder(ue6.M0(2131746105, null)), false, true);
        rfcVar2.m0 = new SpannableStringBuilder("l");
        zn2 zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
        zn2Var.n = 1;
        rfcVar2.m0.setSpan(zn2Var, 0, 1, 33);
        final byte b5 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: p92
            public final /* synthetic */ u92 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bqb bqbVar32;
                byte b22 = b5;
                boolean z2 = false;
                byte b32 = 2;
                u92 u92Var = this.b;
                switch (b22) {
                    case 0:
                        if (u92Var.e.e.h && (bqbVar32 = u92Var.r) != null && bqbVar32.e.h) {
                            u92Var.k0();
                        }
                        if (!u92Var.e.e.h) {
                            z2 = u92Var.a;
                            b32 = 1;
                        }
                        u92Var.i0(b32, z2, true);
                        break;
                    case 1:
                        u92Var.k0();
                        break;
                    default:
                        if (!u92Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = u92Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = u92Var.Y;
                                if (i42 < i52) {
                                    r99.f(-u92Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            bqb bqbVar4 = u92Var.r;
                            Boolean valueOf = (bqbVar4 == null || !u92Var.S.paid_media_allowed) ? null : Boolean.valueOf(bqbVar4.e.h);
                            u92Var.s.setLoading(true);
                            u92Var.N = u92Var.Z;
                            fg7 messagesController = u92Var.getMessagesController();
                            long j = u92Var.T;
                            int i6 = u92Var.Z;
                            ArrayList h0 = u92Var.h0(false);
                            int i7 = u92Var.V;
                            u92Var.U = i7;
                            messagesController.T4(j, i6, h0, i7, valueOf, new n92(u92Var, b32), new m92(u92Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        rtVar.addView(this.F);
        rtVar.addView(this.w, vxe.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, vxe.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        yc ycVar = new yc(this, context);
        this.c = ycVar;
        ycVar.setVisibility(4);
        rtVar.addView(this.c, vxe.e(-1, -2, 80));
        this.R = new qm0(0, new l25(this), q53.f, 350L, false);
        m0();
        n0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = this.J;
        LinkedHashMap linkedHashMap3 = this.I;
        if (!z2) {
            ArrayList arrayList5 = arrayList4;
            LinkedHashMap linkedHashMap4 = linkedHashMap3;
            if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                ArrayList<TLRPC.Reaction> arrayList6 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size = arrayList6.size();
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        linkedHashMap = linkedHashMap4;
                        spannableStringBuilder2 = spannableStringBuilder4;
                        break;
                    }
                    TLRPC.Reaction reaction = arrayList6.get(i7);
                    i7++;
                    TLRPC.Reaction reaction2 = reaction;
                    if (!(reaction2 instanceof TLRPC.TL_reactionEmoji)) {
                        linkedHashMap = linkedHashMap4;
                        arrayList = arrayList5;
                        spannableStringBuilder2 = spannableStringBuilder4;
                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = (TLRPC.TL_reactionCustomEmoji) reaction2;
                            s92 s92Var = this.b;
                            i3 = i7;
                            gm e = r99.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (s92Var != null) {
                                s92Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
                            }
                            i6++;
                            if (i6 < i5) {
                                break;
                            }
                            i7 = i3;
                            spannableStringBuilder4 = spannableStringBuilder2;
                            arrayList5 = arrayList;
                            linkedHashMap4 = linkedHashMap;
                            arrayList6 = arrayList2;
                            document = null;
                        }
                    } else {
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                        if (tL_availableReaction != null) {
                            r99.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                            linkedHashMap = linkedHashMap4;
                            arrayList = arrayList5;
                            spannableStringBuilder2 = spannableStringBuilder4;
                            i6++;
                        } else {
                            continue;
                        }
                    }
                    arrayList2 = arrayList6;
                    i3 = i7;
                    if (i6 < i5) {
                    }
                }
                this.h.append(spannableStringBuilder2);
                i0(1, this.a, false);
                z = true;
                i2 = 2;
            } else {
                linkedHashMap = linkedHashMap4;
                ArrayList arrayList7 = arrayList5;
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    i0(2, this.a, false);
                } else if (z3) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            spannableStringBuilder = spannableStringBuilder5;
                            z = true;
                            break;
                        }
                        Object obj = arrayList3.get(i9);
                        i9++;
                        ArrayList arrayList8 = arrayList7;
                        r99.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
                        spannableStringBuilder = spannableStringBuilder5;
                        z = true;
                        i8++;
                        if (i8 >= i5) {
                            break;
                        }
                        spannableStringBuilder5 = spannableStringBuilder;
                        arrayList7 = arrayList8;
                    }
                    this.h.append(spannableStringBuilder);
                    i2 = 2;
                    i0(2, this.a, false);
                } else {
                    i2 = 2;
                }
            }
            this.e.f(ue6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.J();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                k0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = rtVar;
            return rtVar;
        }
        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
        int size3 = arrayList3.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size3) {
                linkedHashMap2 = linkedHashMap3;
                spannableStringBuilder3 = spannableStringBuilder6;
                break;
            }
            Object obj2 = arrayList3.get(i11);
            i11++;
            ArrayList arrayList9 = arrayList4;
            linkedHashMap2 = linkedHashMap3;
            r99.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
            spannableStringBuilder3 = spannableStringBuilder6;
            i10++;
            if (i10 >= i5) {
                break;
            }
            spannableStringBuilder6 = spannableStringBuilder3;
            linkedHashMap3 = linkedHashMap2;
            arrayList4 = arrayList9;
        }
        this.h.append(spannableStringBuilder3);
        i0(0, this.a, false);
        i2 = 2;
        linkedHashMap = linkedHashMap2;
        z = true;
        this.e.f(ue6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.J();
        if (chatFull.paid_media_allowed) {
            k0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = rtVar;
        return rtVar;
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
            String M0 = ue6.M0(2131743480, "UnsavedChanges");
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131746124, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(ue6.M0(2131754201, "ApplyTheme"), new ed(this) { // from class: l92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b2;
                    u92 u92Var = this.b;
                    switch (b3) {
                        case 0:
                            u92Var.s.performClick();
                            break;
                        default:
                            u92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ue6.M0(2131751363, null), new ed(this) { // from class: l92
                public final /* synthetic */ u92 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b3 = b;
                    u92 u92Var = this.b;
                    switch (b3) {
                        case 0:
                            u92Var.s.performClick();
                            break;
                        default:
                            u92Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            wn5 wn5Var = this.parentLayout;
            if (wn5Var == null || wn5Var.getLastFragment() != this) {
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
            p31.b0(this).Q(R.raw.chats_infotip, 36, gl.T2(ue6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            or7.e().k(or7.j1, 512);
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
        gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, gm.class);
        for (gm gmVar : gmVarArr) {
            this.I.remove(Long.valueOf(gmVar.documentId));
            this.J.remove(Long.valueOf(gmVar.documentId));
            this.b.A(Long.valueOf(gmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
        int w0 = etb.w0(null, z3 ? etb.f6 : etb.e6, false);
        bqb bqbVar = this.e;
        if (!z2) {
            cub.h(z3 ? etb.f6 : etb.e6, null, bqbVar);
        } else if (z3) {
            bqbVar.b(w0, true);
        } else {
            bqbVar.setBackgroundColorAnimatedReverse(w0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53.f).setListener(new n81((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.g3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53.f).start();
            this.F.post(new m92(this, b));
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
                    r99.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.J();
                h5a h5aVar = this.b.q0;
                if (h5aVar != null) {
                    h5aVar.f();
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
        float a = bze.a(f, 0.0f, 1.0f);
        yc ycVar = this.c;
        if (ycVar != null && this.w != null) {
            ycVar.setTranslationY((1.0f - a) * ycVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        bqb bqbVar = this.r;
        boolean z = bqbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            bqbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            gm gmVar = (gm) linkedHashMap.remove(-1L);
            if (gmVar != null) {
                gmVar.setRemoved(new sy1(this, gmVar, (byte) 21));
            }
            c0(gmVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            bqbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                t92 t92Var = new t92(this);
                t92Var.cacheType = vl.f();
                t92Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, t92Var);
                spannableString.setSpan(t92Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(t92Var);
            } catch (Exception e) {
                zd4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        qm0 qm0Var = this.R;
        int round = Math.round((1.0f - (qm0Var != null ? qm0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = gl.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = gl.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(etb.v0(etb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        if (this.F == null) {
            return;
        }
        qm0 qm0Var = this.R;
        int V1 = gl.V1(qm0Var != null ? qm0Var.e : 0.0f, gl.M(72.0f), gl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        vec vecVar = this.F;
        kt5 kt5Var = this.mSystemInsets;
        pg0.i(vecVar, kt5Var.b, kt5Var.d, a.getCurrentActionBarHeight(), V1);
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
        fg7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = vi7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().a4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new n92(this, b));
            getNotificationCenter().b(this, or7.Y4);
            this.L.addAll(getMediaDataController().n);
            or7.e().k(or7.j1, 512);
            getNotificationCenter().b(this, or7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().T4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, or7.Y4);
        getNotificationCenter().n(this, or7.y1);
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
                this.h.K(false);
                gl.e3(new m92(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            bqb bqbVar = this.e;
            if (bqbVar == null || !(bqbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            bqb bqbVar2 = this.e;
            bqbVar2.setBackgroundColor(etb.w0(null, bqbVar2.e.h ? etb.f6 : etb.e6, false));
        } catch (Exception e) {
            zd4.g(e, true);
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
                s92 s92Var = new s92(this, this, getParentActivity(), getResourceProvider(), etb.v0(etb.G6, getResourceProvider()));
                this.b = s92Var;
                s92Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                cub.h(etb.d6, null, this.b);
                this.c.addView(this.b, vxe.e(-1, -2, 80));
                td0 td0Var = new td0(getParentActivity(), getResourceProvider());
                this.d = td0Var;
                td0Var.setOnBackspace(new n92(this, b));
                this.c.addView(this.d, vxe.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            gl.e3(new jc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
