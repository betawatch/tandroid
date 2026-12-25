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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tc2 extends e implements r28 {
    public final Paint H;
    public ptc I;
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
    public ep0 U;
    public final TLRPC.ChatFull V;
    public final long W;
    public int X;
    public int Y;
    public TLRPC.Chat Z;
    public boolean a;
    public TL_stories.TL_premium_boostsStatus a0;
    public rc2 b;
    public int b0;
    public me c;
    public int c0;
    public dg0 d;
    public boolean d0;
    public a4c e;
    public final lc2 e0;
    public m4c f;
    public qc2 h;
    public o5b n;
    public a4c r;
    public muc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public tc2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.h2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new lc2(this, (byte) 6);
        this.W = j;
        this.V = chatFull;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (k0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03cd A[EDGE_INSN: B:54:0x03cd->B:55:0x03cd BREAK  A[LOOP:1: B:42:0x0338->B:53:0x0338], SYNTHETIC] */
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
        this.simpleActionBar.setTitle(uo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        ptc ptcVar = new ptc(this, new nc2(this, b2), null, null);
        this.I = ptcVar;
        ptcVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        xfa xfaVar = new xfa(this, context);
        xfaVar.setFocusableInTouchMode(true);
        xfaVar.requestFocus();
        a4c a4cVar = new a4c(context);
        this.e = a4cVar;
        a4cVar.setHeight(56);
        a4c a4cVar2 = this.e;
        f8c.h(a4cVar2.e.h ? d7c.Z5 : d7c.Y5, null, a4cVar2);
        this.e.setTypeface(cn.o());
        this.e.d(d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
            public final /* synthetic */ tc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a4c a4cVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                tc2 tc2Var = this.b;
                switch (b3) {
                    case 0:
                        if (tc2Var.e.e.h && (a4cVar3 = tc2Var.r) != null && a4cVar3.e.h) {
                            tc2Var.r0();
                        }
                        if (!tc2Var.e.e.h) {
                            z2 = tc2Var.a;
                            b4 = 1;
                        }
                        tc2Var.p0(b4, z2, true);
                        break;
                    case 1:
                        tc2Var.r0();
                        break;
                    default:
                        if (!tc2Var.s.U) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tc2Var.a0;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = tc2Var.b0;
                                if (i4 < i5) {
                                    sl9.f(-tc2Var.W, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            a4c a4cVar4 = tc2Var.r;
                            Boolean valueOf = (a4cVar4 == null || !tc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(a4cVar4.e.h);
                            tc2Var.s.setLoading(true);
                            tc2Var.Q = tc2Var.c0;
                            cq7 messagesController = tc2Var.getMessagesController();
                            long j = tc2Var.W;
                            int i6 = tc2Var.c0;
                            ArrayList o0 = tc2Var.o0(false);
                            int i7 = tc2Var.Y;
                            tc2Var.X = i7;
                            messagesController.Z4(j, i6, o0, i7, valueOf, new mc2(tc2Var, b4), new lc2(tc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        m4c m4cVar = new m4c(12, this.resourceProvider, context);
        this.f = m4cVar;
        tj6 textView = m4cVar.getTextView();
        int i4 = d7c.v6;
        f8c.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(uo6.M0(2131745973, null));
        tr5 tr5Var = new tr5(context);
        tr5Var.setText(uo6.M0(2131753713, null));
        f8c.h(d7c.X5, null, tr5Var);
        tr5Var.setTextSize(15.0f);
        tr5Var.setTopMargin(14);
        i0(tr5Var, false);
        z6c resourceProvider = getResourceProvider();
        int i5 = this.R;
        qc2 qc2Var = new qc2(this, context, resourceProvider, i5);
        this.h = qc2Var;
        byte b3 = 3;
        qc2Var.setOnFocused(new lc2(this, b3));
        i0(this.h, false);
        m4c m4cVar2 = new m4c(12, this.resourceProvider, context);
        f8c.X(m4cVar2.getTextView(), i4, null);
        m4cVar2.setText(cn.R2(uo6.M0(2131745970, null), d7c.Rc, 0, new lc2(this, (byte) 4), getResourceProvider()));
        i0(m4cVar2, true);
        tr5 tr5Var2 = new tr5(context, this.resourceProvider);
        tr5Var2.setText(uo6.M0(2131748306, null));
        i0(tr5Var2, false);
        this.n = new o5b(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.V;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.y3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = chatFull.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        o5b o5bVar = this.n;
        int f = getMessagesController().r4.y3.f();
        n5b n5bVar = new n5b();
        n5bVar.a = 1;
        n5bVar.b = f;
        n5bVar.e = new wfa((byte) 16);
        o5bVar.d(i, n5bVar, new mc2(this, b3));
        i0(this.n, false);
        m4c m4cVar3 = new m4c(12, this.resourceProvider, context);
        m4cVar3.setTopPadding(12);
        m4cVar3.setBottomPadding(16);
        m4cVar3.setText(uo6.M0(2131748305, null));
        i0(m4cVar3, true);
        if (chatFull.paid_media_allowed) {
            a4c a4cVar3 = new a4c(context);
            this.r = a4cVar3;
            a4cVar3.f(uo6.M0(2131752342, null), false, false);
            i0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
                public final /* synthetic */ tc2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a4c a4cVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    tc2 tc2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (tc2Var.e.e.h && (a4cVar32 = tc2Var.r) != null && a4cVar32.e.h) {
                                tc2Var.r0();
                            }
                            if (!tc2Var.e.e.h) {
                                z2 = tc2Var.a;
                                b4 = 1;
                            }
                            tc2Var.p0(b4, z2, true);
                            break;
                        case 1:
                            tc2Var.r0();
                            break;
                        default:
                            if (!tc2Var.s.U) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tc2Var.a0;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = tc2Var.b0;
                                    if (i42 < i52) {
                                        sl9.f(-tc2Var.W, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                a4c a4cVar4 = tc2Var.r;
                                Boolean valueOf = (a4cVar4 == null || !tc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(a4cVar4.e.h);
                                tc2Var.s.setLoading(true);
                                tc2Var.Q = tc2Var.c0;
                                cq7 messagesController = tc2Var.getMessagesController();
                                long j = tc2Var.W;
                                int i6 = tc2Var.c0;
                                ArrayList o0 = tc2Var.o0(false);
                                int i7 = tc2Var.Y;
                                tc2Var.X = i7;
                                messagesController.Z4(j, i6, o0, i7, valueOf, new mc2(tc2Var, b4), new lc2(tc2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            m4c m4cVar4 = new m4c(12, this.resourceProvider, context);
            f8c.X(m4cVar4.getTextView(), i4, null);
            m4cVar4.setTopPadding(12);
            m4cVar4.setBottomPadding(70);
            m4cVar4.setText(cn.c4(uo6.M0(2131752341, null), new lc2(this, (byte) 5)));
            i0(m4cVar4, true);
        } else {
            m4cVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        f8c.s(this.x, d7c.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, eff.e(-1, -1, v28.D1));
        muc mucVar = new muc(getResourceProvider(), context, true);
        this.s = mucVar;
        mucVar.f();
        muc mucVar2 = this.s;
        mucVar2.getClass();
        mucVar2.i(new SpannableStringBuilder(uo6.M0(2131745952, null)), false, true);
        mucVar2.p0 = new SpannableStringBuilder("l");
        nr2 nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
        nr2Var.n = 1;
        mucVar2.p0.setSpan(nr2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: oc2
            public final /* synthetic */ tc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a4c a4cVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                tc2 tc2Var = this.b;
                switch (b32) {
                    case 0:
                        if (tc2Var.e.e.h && (a4cVar32 = tc2Var.r) != null && a4cVar32.e.h) {
                            tc2Var.r0();
                        }
                        if (!tc2Var.e.e.h) {
                            z2 = tc2Var.a;
                            b42 = 1;
                        }
                        tc2Var.p0(b42, z2, true);
                        break;
                    case 1:
                        tc2Var.r0();
                        break;
                    default:
                        if (!tc2Var.s.U) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = tc2Var.a0;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = tc2Var.b0;
                                if (i42 < i52) {
                                    sl9.f(-tc2Var.W, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            a4c a4cVar4 = tc2Var.r;
                            Boolean valueOf = (a4cVar4 == null || !tc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(a4cVar4.e.h);
                            tc2Var.s.setLoading(true);
                            tc2Var.Q = tc2Var.c0;
                            cq7 messagesController = tc2Var.getMessagesController();
                            long j = tc2Var.W;
                            int i6 = tc2Var.c0;
                            ArrayList o0 = tc2Var.o0(false);
                            int i7 = tc2Var.Y;
                            tc2Var.X = i7;
                            messagesController.Z4(j, i6, o0, i7, valueOf, new mc2(tc2Var, b42), new lc2(tc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        xfaVar.addView(this.I);
        xfaVar.addView(this.w, eff.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, eff.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        s0();
        me meVar = new me(this, context);
        this.c = meVar;
        meVar.setVisibility(4);
        xfaVar.addView(this.c, eff.e(-1, -2, 80));
        this.U = new ep0(0, new wvd((Object) this, (byte) 20), k93.f, 350L, false);
        t0();
        v0();
        TLRPC.ChatReactions chatReactions = chatFull.available_reactions;
        boolean z2 = chatReactions instanceof TLRPC.TL_chatReactionsAll;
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
                sl9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
            if (!(chatReactions instanceof TLRPC.TL_chatReactionsSome)) {
                boolean z3 = chatReactions instanceof TLRPC.TL_chatReactionsNone;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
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
                            sl9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        this.e.f(uo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            r0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = xfaVar;
                        return xfaVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(uo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    r0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = xfaVar;
                return xfaVar;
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
                        rc2 rc2Var = this.b;
                        i3 = i11;
                        co e = sl9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (rc2Var != null) {
                            rc2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                        sl9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(uo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = xfaVar;
        return xfaVar;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            dx5 dx5Var = this.parentLayout;
            if (dx5Var == null || dx5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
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

    public final void j0(co coVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(coVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            co[] coVarArr = (co[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), co.class);
            for (co coVar2 : coVarArr) {
                coVar2.setAnimateChanges();
            }
        }
    }

    public final boolean k0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.a0;
        final byte b2 = 0;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = uo6.M0(2131743284, "UnsavedChanges");
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(uo6.M0(2131754169, "ApplyTheme"), new we(this) { // from class: kc2
                public final /* synthetic */ tc2 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b2;
                    tc2 tc2Var = this.b;
                    switch (b3) {
                        case 0:
                            tc2Var.s.performClick();
                            break;
                        default:
                            tc2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131751329, null), new we(this) { // from class: kc2
                public final /* synthetic */ tc2 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b3 = b;
                    tc2 tc2Var = this.b;
                    switch (b3) {
                        case 0:
                            tc2Var.s.performClick();
                            break;
                        default:
                            tc2Var.finishFragment();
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
            b61.b0(this).Q(R.raw.chats_infotip, 36, cn.W2(uo6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            v28.e().k(v28.l1, 512);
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
        co[] coVarArr = (co[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, co.class);
        for (co coVar : coVarArr) {
            this.L.remove(Long.valueOf(coVar.documentId));
            this.M.remove(Long.valueOf(coVar.documentId));
            this.b.z(Long.valueOf(coVar.documentId));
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
        cq7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            TLRPC.Chat Q = qs7.a0(this.currentAccount).Q(j);
            this.Z = Q;
            if (Q != null) {
                getMessagesController().g4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new mc2(this, b));
            getNotificationCenter().b(this, v28.e5);
            this.O.addAll(getMediaDataController().n);
            v28.e().k(v28.l1, 512);
            getNotificationCenter().b(this, v28.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cn.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().Z4(this.W, this.c0, o0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, v28.e5);
        getNotificationCenter().n(this, v28.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        s0();
        t0();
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
                cn.h3(new lc2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a4c a4cVar = this.e;
            if (a4cVar == null || !(a4cVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            a4c a4cVar2 = this.e;
            a4cVar2.setBackgroundColor(d7c.v0(null, a4cVar2.e.h ? d7c.Z5 : d7c.Y5, false));
        } catch (Exception e) {
            rk4.g(e, true);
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
                rc2 rc2Var = new rc2(this, this, getParentActivity(), getResourceProvider(), d7c.u0(d7c.A6, getResourceProvider()));
                this.b = rc2Var;
                rc2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                f8c.h(d7c.X5, null, this.b);
                this.c.addView(this.b, eff.e(-1, -2, 80));
                dg0 dg0Var = new dg0(getParentActivity(), getResourceProvider());
                this.d = dg0Var;
                dg0Var.setOnBackspace(new mc2(this, b));
                this.c.addView(this.d, eff.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            cn.h3(new wd((byte) 22), 200L);
        }
    }

    public final void p0(int i, boolean z, boolean z2) {
        if (this.c0 == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = d7c.v0(null, z3 ? d7c.Z5 : d7c.Y5, false);
        a4c a4cVar = this.e;
        if (!z2) {
            f8c.h(z3 ? d7c.Z5 : d7c.Y5, null, a4cVar);
        } else if (z3) {
            a4cVar.b(v0, true);
        } else {
            a4cVar.setBackgroundColorAnimatedReverse(v0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93.f).setListener(new p01(this, (byte) 25)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(k93.f).start();
            this.I.post(new lc2(this, b));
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
                    sl9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                wha whaVar = this.b.t0;
                if (whaVar != null) {
                    whaVar.f();
                }
                l0(false);
            }
        }
    }

    public final void q0(float f) {
        float a = igf.a(f, 0.0f, 1.0f);
        me meVar = this.c;
        if (meVar != null && this.w != null) {
            meVar.setTranslationY((1.0f - a) * meVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        s0();
        v0();
    }

    public final void r0() {
        a4c a4cVar = this.r;
        boolean z = a4cVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            a4cVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            co coVar = (co) linkedHashMap.remove(-1L);
            if (coVar != null) {
                coVar.setRemoved(new a12(this, coVar, (byte) 22));
            }
            j0(coVar);
            this.b.w(-1L, true);
            l0(false);
            this.h.setMaxLength(i);
            p0(this.c0, this.a, true);
        } else {
            a4cVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                sc2 sc2Var = new sc2(this);
                sc2Var.cacheType = rn.f();
                sc2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, sc2Var);
                spannableString.setSpan(sc2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                l0(true);
                j0(sc2Var);
            } catch (Exception e) {
                rk4.g(e, true);
            }
            p0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void s0() {
        if (this.w == null || this.s == null) {
            return;
        }
        ep0 ep0Var = this.U;
        int round = Math.round((1.0f - (ep0Var != null ? ep0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = cn.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = cn.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void t0() {
        if (this.c != null) {
            this.H.setColor(d7c.u0(d7c.X5, this.resourceProvider));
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
        ep0 ep0Var = this.U;
        int Y1 = cn.Y1(ep0Var != null ? ep0Var.e : 0.0f, cn.M(72.0f), cn.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        ptc ptcVar = this.I;
        x26 x26Var = this.mSystemInsets;
        zi0.i(ptcVar, x26Var.b, x26Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
