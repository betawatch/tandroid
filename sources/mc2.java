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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mc2 extends e implements m28 {
    public final Paint H;
    public qce I;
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
    public bp0 U;
    public final TLRPC.ChatFull V;
    public final long W;
    public int X;
    public int Y;
    public TLRPC.Chat Z;
    public boolean a;
    public goc a0;
    public kc2 b;
    public int b0;
    public me c;
    public int c0;
    public bg0 d;
    public boolean d0;
    public cnd e;
    public final ec2 e0;
    public ond f;
    public jc2 h;
    public h5b n;
    public cnd r;
    public ode s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public mc2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.i2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new ec2(this, (byte) 6);
        this.W = j;
        this.V = chatFull;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (l0(true)) {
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
        this.simpleActionBar.setTitle(oo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        qce qceVar = new qce(this, new gc2(this, b2), null, null);
        this.I = qceVar;
        qceVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        qfa qfaVar = new qfa(this, context);
        qfaVar.setFocusableInTouchMode(true);
        qfaVar.requestFocus();
        cnd cndVar = new cnd(context);
        this.e = cndVar;
        cndVar.setHeight(56);
        cnd cndVar2 = this.e;
        hrd.h(cndVar2.e.h ? fqd.Z5 : fqd.Y5, null, cndVar2);
        this.e.setTypeface(an.o());
        this.e.d(fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: hc2
            public final /* synthetic */ mc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cnd cndVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                mc2 mc2Var = this.b;
                switch (b3) {
                    case 0:
                        if (mc2Var.e.e.h && (cndVar3 = mc2Var.r) != null && cndVar3.e.h) {
                            mc2Var.s0();
                        }
                        if (!mc2Var.e.e.h) {
                            z2 = mc2Var.a;
                            b4 = 1;
                        }
                        mc2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        mc2Var.s0();
                        break;
                    default:
                        if (!mc2Var.s.U) {
                            goc gocVar = mc2Var.a0;
                            if (gocVar != null) {
                                int i4 = gocVar.level;
                                int i5 = mc2Var.b0;
                                if (i4 < i5) {
                                    nl9.f(-mc2Var.W, i5, gocVar);
                                    break;
                                }
                            }
                            cnd cndVar4 = mc2Var.r;
                            Boolean valueOf = (cndVar4 == null || !mc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(cndVar4.e.h);
                            mc2Var.s.setLoading(true);
                            mc2Var.Q = mc2Var.c0;
                            wp7 messagesController = mc2Var.getMessagesController();
                            long j = mc2Var.W;
                            int i6 = mc2Var.c0;
                            ArrayList p0 = mc2Var.p0(false);
                            int i7 = mc2Var.Y;
                            mc2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new fc2(mc2Var, b4), new ec2(mc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        ond ondVar = new ond(12, this.resourceProvider, context);
        this.f = ondVar;
        nj6 textView = ondVar.getTextView();
        int i4 = fqd.v6;
        hrd.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(oo6.M0(2131745973, null));
        mr5 mr5Var = new mr5(context);
        mr5Var.setText(oo6.M0(2131753713, null));
        hrd.h(fqd.X5, null, mr5Var);
        mr5Var.setTextSize(15.0f);
        mr5Var.setTopMargin(14);
        j0(mr5Var, false);
        bqd resourceProvider = getResourceProvider();
        int i5 = this.R;
        jc2 jc2Var = new jc2(this, context, resourceProvider, i5);
        this.h = jc2Var;
        byte b3 = 3;
        jc2Var.setOnFocused(new ec2(this, b3));
        j0(this.h, false);
        ond ondVar2 = new ond(12, this.resourceProvider, context);
        hrd.X(ondVar2.getTextView(), i4, null);
        ondVar2.setText(an.S2(oo6.M0(2131745970, null), fqd.Rc, 0, new ec2(this, (byte) 4), getResourceProvider()));
        j0(ondVar2, true);
        mr5 mr5Var2 = new mr5(context, this.resourceProvider);
        mr5Var2.setText(oo6.M0(2131748306, null));
        j0(mr5Var2, false);
        this.n = new h5b(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.V;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.z3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = chatFull.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        h5b h5bVar = this.n;
        int f = getMessagesController().r4.z3.f();
        g5b g5bVar = new g5b();
        g5bVar.a = 1;
        g5bVar.b = f;
        g5bVar.e = new pfa((byte) 16);
        h5bVar.d(i, g5bVar, new fc2(this, b3));
        j0(this.n, false);
        ond ondVar3 = new ond(12, this.resourceProvider, context);
        ondVar3.setTopPadding(12);
        ondVar3.setBottomPadding(16);
        ondVar3.setText(oo6.M0(2131748305, null));
        j0(ondVar3, true);
        if (chatFull.paid_media_allowed) {
            cnd cndVar3 = new cnd(context);
            this.r = cndVar3;
            cndVar3.f(oo6.M0(2131752342, null), false, false);
            j0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: hc2
                public final /* synthetic */ mc2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    cnd cndVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    mc2 mc2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (mc2Var.e.e.h && (cndVar32 = mc2Var.r) != null && cndVar32.e.h) {
                                mc2Var.s0();
                            }
                            if (!mc2Var.e.e.h) {
                                z2 = mc2Var.a;
                                b4 = 1;
                            }
                            mc2Var.q0(b4, z2, true);
                            break;
                        case 1:
                            mc2Var.s0();
                            break;
                        default:
                            if (!mc2Var.s.U) {
                                goc gocVar = mc2Var.a0;
                                if (gocVar != null) {
                                    int i42 = gocVar.level;
                                    int i52 = mc2Var.b0;
                                    if (i42 < i52) {
                                        nl9.f(-mc2Var.W, i52, gocVar);
                                        break;
                                    }
                                }
                                cnd cndVar4 = mc2Var.r;
                                Boolean valueOf = (cndVar4 == null || !mc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(cndVar4.e.h);
                                mc2Var.s.setLoading(true);
                                mc2Var.Q = mc2Var.c0;
                                wp7 messagesController = mc2Var.getMessagesController();
                                long j = mc2Var.W;
                                int i6 = mc2Var.c0;
                                ArrayList p0 = mc2Var.p0(false);
                                int i7 = mc2Var.Y;
                                mc2Var.X = i7;
                                messagesController.a5(j, i6, p0, i7, valueOf, new fc2(mc2Var, b4), new ec2(mc2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            ond ondVar4 = new ond(12, this.resourceProvider, context);
            hrd.X(ondVar4.getTextView(), i4, null);
            ondVar4.setTopPadding(12);
            ondVar4.setBottomPadding(70);
            ondVar4.setText(an.d4(oo6.M0(2131752341, null), new ec2(this, (byte) 5)));
            j0(ondVar4, true);
        } else {
            ondVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        hrd.s(this.x, fqd.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, hyg.e(-1, -1, q28.D1));
        ode odeVar = new ode(getResourceProvider(), context, true);
        this.s = odeVar;
        odeVar.f();
        ode odeVar2 = this.s;
        odeVar2.getClass();
        odeVar2.i(new SpannableStringBuilder(oo6.M0(2131745952, null)), false, true);
        odeVar2.p0 = new SpannableStringBuilder("l");
        gr2 gr2Var = new gr2(R.drawable.mini_switch_lock, 0);
        gr2Var.n = 1;
        odeVar2.p0.setSpan(gr2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: hc2
            public final /* synthetic */ mc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cnd cndVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                mc2 mc2Var = this.b;
                switch (b32) {
                    case 0:
                        if (mc2Var.e.e.h && (cndVar32 = mc2Var.r) != null && cndVar32.e.h) {
                            mc2Var.s0();
                        }
                        if (!mc2Var.e.e.h) {
                            z2 = mc2Var.a;
                            b42 = 1;
                        }
                        mc2Var.q0(b42, z2, true);
                        break;
                    case 1:
                        mc2Var.s0();
                        break;
                    default:
                        if (!mc2Var.s.U) {
                            goc gocVar = mc2Var.a0;
                            if (gocVar != null) {
                                int i42 = gocVar.level;
                                int i52 = mc2Var.b0;
                                if (i42 < i52) {
                                    nl9.f(-mc2Var.W, i52, gocVar);
                                    break;
                                }
                            }
                            cnd cndVar4 = mc2Var.r;
                            Boolean valueOf = (cndVar4 == null || !mc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(cndVar4.e.h);
                            mc2Var.s.setLoading(true);
                            mc2Var.Q = mc2Var.c0;
                            wp7 messagesController = mc2Var.getMessagesController();
                            long j = mc2Var.W;
                            int i6 = mc2Var.c0;
                            ArrayList p0 = mc2Var.p0(false);
                            int i7 = mc2Var.Y;
                            mc2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new fc2(mc2Var, b42), new ec2(mc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        qfaVar.addView(this.I);
        qfaVar.addView(this.w, hyg.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, hyg.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        t0();
        me meVar = new me(this, context);
        this.c = meVar;
        meVar.setVisibility(4);
        qfaVar.addView(this.c, hyg.e(-1, -2, 80));
        this.U = new bp0(0, new h3a((Object) this, (byte) 23), c93.f, 350L, false);
        u0();
        v0();
        x0c x0cVar = chatFull.available_reactions;
        boolean z2 = x0cVar instanceof y0c;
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
                nl9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
                spannableStringBuilder3 = spannableStringBuilder4;
                i6++;
                if (i6 >= i5) {
                    break;
                }
                spannableStringBuilder4 = spannableStringBuilder3;
            }
            this.h.append(spannableStringBuilder3);
            q0(0, this.a, false);
            z = true;
        } else {
            if (!(x0cVar instanceof a1c)) {
                boolean z3 = x0cVar instanceof z0c;
                if (z3 && chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                    i2 = 2;
                    q0(2, this.a, false);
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
                            nl9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        q0(2, this.a, false);
                        this.e.f(oo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            s0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = qfaVar;
                        return qfaVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(oo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    s0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = qfaVar;
                return qfaVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((a1c) x0cVar).reactions;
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
                        kc2 kc2Var = this.b;
                        i3 = i11;
                        ao e = nl9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (kc2Var != null) {
                            kc2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                        nl9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
            q0(1, this.a, false);
            z = true;
        }
        i2 = 2;
        this.e.f(oo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = qfaVar;
        return qfaVar;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            ww5 ww5Var = this.parentLayout;
            if (ww5Var == null || ww5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.I;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(View view, boolean z) {
        this.J.add(view);
        this.K.add(Boolean.valueOf(z));
    }

    public final void k0(ao aoVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(aoVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            ao[] aoVarArr = (ao[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), ao.class);
            for (ao aoVar2 : aoVarArr) {
                aoVar2.setAnimateChanges();
            }
        }
    }

    public final boolean l0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        goc gocVar = this.a0;
        final byte b2 = 0;
        if (gocVar != null && gocVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = oo6.M0(2131743284, "UnsavedChanges");
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(oo6.M0(2131754169, "ApplyTheme"), new ve(this) { // from class: dc2
                public final /* synthetic */ mc2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b2;
                    mc2 mc2Var = this.b;
                    switch (b3) {
                        case 0:
                            mc2Var.s.performClick();
                            break;
                        default:
                            mc2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(oo6.M0(2131751329, null), new ve(this) { // from class: dc2
                public final /* synthetic */ mc2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b;
                    mc2 mc2Var = this.b;
                    switch (b3) {
                        case 0:
                            mc2Var.s.performClick();
                            break;
                        default:
                            mc2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void m0(boolean z) {
        if (this.a0 == null) {
            return;
        }
        if (this.c0 == 0) {
            this.c0 = 1;
        }
        int size = p0(true).size();
        this.b0 = size;
        if (this.a0.level >= size) {
            this.s.g(null, true);
            return;
        }
        if (z) {
            w51.b0(this).Q(R.raw.chats_infotip, 36, an.X2(oo6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
        }
        this.s.setLvlRequiredState(this.b0);
    }

    public final void n0() {
        if (this.S) {
            this.S = false;
            if (!Build.MODEL.toLowerCase().startsWith("zte") || Build.VERSION.SDK_INT > 28) {
                this.h.clearFocus();
            } else {
                this.I.setFocusableInTouchMode(true);
                this.I.requestFocus();
            }
            q28.e().k(q28.l1, 512);
            this.c.setLayerType(2, null);
            this.U.a(false, true);
        }
    }

    public final boolean o0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, ao.class);
        for (ao aoVar : aoVarArr) {
            this.L.remove(Long.valueOf(aoVar.documentId));
            this.M.remove(Long.valueOf(aoVar.documentId));
            this.b.z(Long.valueOf(aoVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        m0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.S) {
            if (z) {
                n0();
                return false;
            }
        } else if (!l0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        wp7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            TLRPC.Chat R = ms7.b0(this.currentAccount).R(j);
            this.Z = R;
            if (R != null) {
                getMessagesController().h4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new fc2(this, b));
            getNotificationCenter().b(this, q28.e5);
            this.O.addAll(getMediaDataController().n);
            q28.e().k(q28.l1, 512);
            getNotificationCenter().b(this, q28.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        an.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().a5(this.W, this.c0, p0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, q28.e5);
        getNotificationCenter().n(this, q28.A1);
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
                an.i3(new ec2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            cnd cndVar = this.e;
            if (cndVar == null || !(cndVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            cnd cndVar2 = this.e;
            cndVar2.setBackgroundColor(fqd.v0(null, cndVar2.e.h ? fqd.Z5 : fqd.Y5, false));
        } catch (Exception e) {
            lk4.g(e, true);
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
                kc2 kc2Var = new kc2(this, this, getParentActivity(), getResourceProvider(), fqd.u0(fqd.A6, getResourceProvider()));
                this.b = kc2Var;
                kc2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                hrd.h(fqd.X5, null, this.b);
                this.c.addView(this.b, hyg.e(-1, -2, 80));
                bg0 bg0Var = new bg0(getParentActivity(), getResourceProvider());
                this.d = bg0Var;
                bg0Var.setOnBackspace(new fc2(this, b));
                this.c.addView(this.d, hyg.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            an.i3(new wd((byte) 22), 200L);
        }
    }

    public final ArrayList p0(boolean z) {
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

    public final void q0(int i, boolean z, boolean z2) {
        if (this.c0 == i && this.a == z) {
            return;
        }
        this.a = z;
        byte b = 1;
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = fqd.v0(null, z3 ? fqd.Z5 : fqd.Y5, false);
        cnd cndVar = this.e;
        if (!z2) {
            hrd.h(z3 ? fqd.Z5 : fqd.Y5, null, cndVar);
        } else if (z3) {
            cndVar.b(v0, true);
        } else {
            cndVar.setBackgroundColorAnimatedReverse(v0);
        }
        this.c0 = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(false);
                return;
            } else {
                n0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93.f).setListener(new k01(this, (byte) 25)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(c93.f).start();
            this.I.post(new ec2(this, b));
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
                    nl9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                pha phaVar = this.b.t0;
                if (phaVar != null) {
                    phaVar.f();
                }
                m0(false);
            }
        }
    }

    public final void r0(float f) {
        float a = lzg.a(f, 0.0f, 1.0f);
        me meVar = this.c;
        if (meVar != null && this.w != null) {
            meVar.setTranslationY((1.0f - a) * meVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        cnd cndVar = this.r;
        boolean z = cndVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            cndVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            ao aoVar = (ao) linkedHashMap.remove(-1L);
            if (aoVar != null) {
                aoVar.setRemoved(new u02(this, aoVar, (byte) 22));
            }
            k0(aoVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            cndVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                lc2 lc2Var = new lc2(this);
                lc2Var.cacheType = pn.f();
                lc2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, lc2Var);
                spannableString.setSpan(lc2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(lc2Var);
            } catch (Exception e) {
                lk4.g(e, true);
            }
            q0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        if (this.w == null || this.s == null) {
            return;
        }
        bp0 bp0Var = this.U;
        int round = Math.round((1.0f - (bp0Var != null ? bp0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = an.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = an.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(fqd.u0(fqd.X5, this.resourceProvider));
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
        bp0 bp0Var = this.U;
        int Y1 = an.Y1(bp0Var != null ? bp0Var.e : 0.0f, an.M(72.0f), an.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        qce qceVar = this.I;
        r26 r26Var = this.mSystemInsets;
        wi0.i(qceVar, r26Var.b, r26Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
