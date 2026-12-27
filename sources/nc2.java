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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nc2 extends e implements a38 {
    public final Paint H;
    public cee I;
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
    public opc a0;
    public lc2 b;
    public int b0;
    public me c;
    public int c0;
    public bg0 d;
    public boolean d0;
    public lod e;
    public final fc2 e0;
    public xod f;
    public kc2 h;
    public g6b n;
    public lod r;
    public afe s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public nc2(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.H = new Paint();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new LinkedHashMap();
        this.M = new ArrayList();
        this.N = new LinkedHashMap();
        this.O = new ArrayList();
        this.R = getMessagesController().r4.j2.f();
        this.S = false;
        this.c0 = -1;
        this.e0 = new fc2(this, (byte) 6);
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
        this.simpleActionBar.setTitle(qo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 24));
        final byte b2 = 0;
        cee ceeVar = new cee(this, new hc2(this, b2), null, null);
        this.I = ceeVar;
        ceeVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        pga pgaVar = new pga(this, context);
        pgaVar.setFocusableInTouchMode(true);
        pgaVar.requestFocus();
        lod lodVar = new lod(context);
        this.e = lodVar;
        lodVar.setHeight(56);
        lod lodVar2 = this.e;
        qsd.h(lodVar2.e.h ? ord.Z5 : ord.Y5, null, lodVar2);
        this.e.setTypeface(an.o());
        this.e.d(ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ic2
            public final /* synthetic */ nc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lod lodVar3;
                byte b3 = b2;
                boolean z2 = false;
                byte b4 = 2;
                nc2 nc2Var = this.b;
                switch (b3) {
                    case 0:
                        if (nc2Var.e.e.h && (lodVar3 = nc2Var.r) != null && lodVar3.e.h) {
                            nc2Var.s0();
                        }
                        if (!nc2Var.e.e.h) {
                            z2 = nc2Var.a;
                            b4 = 1;
                        }
                        nc2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        nc2Var.s0();
                        break;
                    default:
                        if (!nc2Var.s.U) {
                            opc opcVar = nc2Var.a0;
                            if (opcVar != null) {
                                int i4 = opcVar.level;
                                int i5 = nc2Var.b0;
                                if (i4 < i5) {
                                    mm9.f(-nc2Var.W, i5, opcVar);
                                    break;
                                }
                            }
                            lod lodVar4 = nc2Var.r;
                            Boolean valueOf = (lodVar4 == null || !nc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(lodVar4.e.h);
                            nc2Var.s.setLoading(true);
                            nc2Var.Q = nc2Var.c0;
                            kq7 messagesController = nc2Var.getMessagesController();
                            long j = nc2Var.W;
                            int i6 = nc2Var.c0;
                            ArrayList p0 = nc2Var.p0(false);
                            int i7 = nc2Var.Y;
                            nc2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new gc2(nc2Var, b4), new fc2(nc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        xod xodVar = new xod(12, this.resourceProvider, context);
        this.f = xodVar;
        pj6 textView = xodVar.getTextView();
        int i4 = ord.v6;
        qsd.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(qo6.M0(2131745973, null));
        or5 or5Var = new or5(context);
        or5Var.setText(qo6.M0(2131753713, null));
        qsd.h(ord.X5, null, or5Var);
        or5Var.setTextSize(15.0f);
        or5Var.setTopMargin(14);
        j0(or5Var, false);
        krd resourceProvider = getResourceProvider();
        int i5 = this.R;
        kc2 kc2Var = new kc2(this, context, resourceProvider, i5);
        this.h = kc2Var;
        byte b3 = 3;
        kc2Var.setOnFocused(new fc2(this, b3));
        j0(this.h, false);
        xod xodVar2 = new xod(12, this.resourceProvider, context);
        qsd.X(xodVar2.getTextView(), i4, null);
        xodVar2.setText(an.S2(qo6.M0(2131745970, null), ord.Rc, 0, new fc2(this, (byte) 4), getResourceProvider()));
        j0(xodVar2, true);
        or5 or5Var2 = new or5(context, this.resourceProvider);
        or5Var2.setText(qo6.M0(2131748306, null));
        j0(or5Var2, false);
        this.n = new g6b(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.V;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.A3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = chatFull.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        g6b g6bVar = this.n;
        int f = getMessagesController().r4.A3.f();
        f6b f6bVar = new f6b();
        f6bVar.a = 1;
        f6bVar.b = f;
        f6bVar.e = new oga((byte) 16);
        g6bVar.d(i, f6bVar, new gc2(this, b3));
        j0(this.n, false);
        xod xodVar3 = new xod(12, this.resourceProvider, context);
        xodVar3.setTopPadding(12);
        xodVar3.setBottomPadding(16);
        xodVar3.setText(qo6.M0(2131748305, null));
        j0(xodVar3, true);
        if (chatFull.paid_media_allowed) {
            lod lodVar3 = new lod(context);
            this.r = lodVar3;
            lodVar3.f(qo6.M0(2131752342, null), false, false);
            j0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ic2
                public final /* synthetic */ nc2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lod lodVar32;
                    byte b32 = b;
                    boolean z2 = false;
                    byte b4 = 2;
                    nc2 nc2Var = this.b;
                    switch (b32) {
                        case 0:
                            if (nc2Var.e.e.h && (lodVar32 = nc2Var.r) != null && lodVar32.e.h) {
                                nc2Var.s0();
                            }
                            if (!nc2Var.e.e.h) {
                                z2 = nc2Var.a;
                                b4 = 1;
                            }
                            nc2Var.q0(b4, z2, true);
                            break;
                        case 1:
                            nc2Var.s0();
                            break;
                        default:
                            if (!nc2Var.s.U) {
                                opc opcVar = nc2Var.a0;
                                if (opcVar != null) {
                                    int i42 = opcVar.level;
                                    int i52 = nc2Var.b0;
                                    if (i42 < i52) {
                                        mm9.f(-nc2Var.W, i52, opcVar);
                                        break;
                                    }
                                }
                                lod lodVar4 = nc2Var.r;
                                Boolean valueOf = (lodVar4 == null || !nc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(lodVar4.e.h);
                                nc2Var.s.setLoading(true);
                                nc2Var.Q = nc2Var.c0;
                                kq7 messagesController = nc2Var.getMessagesController();
                                long j = nc2Var.W;
                                int i6 = nc2Var.c0;
                                ArrayList p0 = nc2Var.p0(false);
                                int i7 = nc2Var.Y;
                                nc2Var.X = i7;
                                messagesController.a5(j, i6, p0, i7, valueOf, new gc2(nc2Var, b4), new fc2(nc2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            xod xodVar4 = new xod(12, this.resourceProvider, context);
            qsd.X(xodVar4.getTextView(), i4, null);
            xodVar4.setTopPadding(12);
            xodVar4.setBottomPadding(70);
            xodVar4.setText(an.d4(qo6.M0(2131752341, null), new fc2(this, (byte) 5)));
            j0(xodVar4, true);
        } else {
            xodVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        qsd.s(this.x, ord.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, tzg.e(-1, -1, e38.D1));
        afe afeVar = new afe(getResourceProvider(), context, true);
        this.s = afeVar;
        afeVar.f();
        afe afeVar2 = this.s;
        afeVar2.getClass();
        afeVar2.i(new SpannableStringBuilder(qo6.M0(2131745952, null)), false, true);
        afeVar2.p0 = new SpannableStringBuilder("l");
        hr2 hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
        hr2Var.n = 1;
        afeVar2.p0.setSpan(hr2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ic2
            public final /* synthetic */ nc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lod lodVar32;
                byte b32 = b4;
                boolean z2 = false;
                byte b42 = 2;
                nc2 nc2Var = this.b;
                switch (b32) {
                    case 0:
                        if (nc2Var.e.e.h && (lodVar32 = nc2Var.r) != null && lodVar32.e.h) {
                            nc2Var.s0();
                        }
                        if (!nc2Var.e.e.h) {
                            z2 = nc2Var.a;
                            b42 = 1;
                        }
                        nc2Var.q0(b42, z2, true);
                        break;
                    case 1:
                        nc2Var.s0();
                        break;
                    default:
                        if (!nc2Var.s.U) {
                            opc opcVar = nc2Var.a0;
                            if (opcVar != null) {
                                int i42 = opcVar.level;
                                int i52 = nc2Var.b0;
                                if (i42 < i52) {
                                    mm9.f(-nc2Var.W, i52, opcVar);
                                    break;
                                }
                            }
                            lod lodVar4 = nc2Var.r;
                            Boolean valueOf = (lodVar4 == null || !nc2Var.V.paid_media_allowed) ? null : Boolean.valueOf(lodVar4.e.h);
                            nc2Var.s.setLoading(true);
                            nc2Var.Q = nc2Var.c0;
                            kq7 messagesController = nc2Var.getMessagesController();
                            long j = nc2Var.W;
                            int i6 = nc2Var.c0;
                            ArrayList p0 = nc2Var.p0(false);
                            int i7 = nc2Var.Y;
                            nc2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new gc2(nc2Var, b42), new fc2(nc2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        pgaVar.addView(this.I);
        pgaVar.addView(this.w, tzg.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, tzg.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        t0();
        me meVar = new me(this, context);
        this.c = meVar;
        meVar.setVisibility(4);
        pgaVar.addView(this.c, tzg.e(-1, -2, 80));
        this.U = new bp0(0, new g4a((Object) this, (byte) 23), d93.f, 350L, false);
        u0();
        v0();
        e2c e2cVar = chatFull.available_reactions;
        boolean z2 = e2cVar instanceof f2c;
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
                mm9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
            if (!(e2cVar instanceof h2c)) {
                boolean z3 = e2cVar instanceof g2c;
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
                            mm9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        this.e.f(qo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                            s0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = pgaVar;
                        return pgaVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(qo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (chatFull.paid_media_allowed) {
                    s0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = pgaVar;
                return pgaVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((h2c) e2cVar).reactions;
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
                        lc2 lc2Var = this.b;
                        i3 = i11;
                        ao e = mm9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (lc2Var != null) {
                            lc2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                        mm9.a(tL_availableReaction, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(qo6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = pgaVar;
        return pgaVar;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var == null || yw5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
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
        opc opcVar = this.a0;
        final byte b2 = 0;
        if (opcVar != null && opcVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = qo6.M0(2131743284, "UnsavedChanges");
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(qo6.M0(2131754169, "ApplyTheme"), new ve(this) { // from class: ec2
                public final /* synthetic */ nc2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b2;
                    nc2 nc2Var = this.b;
                    switch (b3) {
                        case 0:
                            nc2Var.s.performClick();
                            break;
                        default:
                            nc2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131751329, null), new ve(this) { // from class: ec2
                public final /* synthetic */ nc2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b3 = b;
                    nc2 nc2Var = this.b;
                    switch (b3) {
                        case 0:
                            nc2Var.s.performClick();
                            break;
                        default:
                            nc2Var.finishFragment();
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
            x51.b0(this).Q(R.raw.chats_infotip, 36, an.X2(qo6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            e38.e().k(e38.l1, 512);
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
        kq7 messagesController = getMessagesController();
        long j = this.W;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            TLRPC.Chat R = at7.b0(this.currentAccount).R(j);
            this.Z = R;
            if (R != null) {
                getMessagesController().h4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new gc2(this, b));
            getNotificationCenter().b(this, e38.e5);
            this.O.addAll(getMediaDataController().n);
            e38.e().k(e38.l1, 512);
            getNotificationCenter().b(this, e38.A1);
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
        getNotificationCenter().n(this, e38.e5);
        getNotificationCenter().n(this, e38.A1);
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
                an.i3(new fc2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            lod lodVar = this.e;
            if (lodVar == null || !(lodVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            lod lodVar2 = this.e;
            lodVar2.setBackgroundColor(ord.v0(null, lodVar2.e.h ? ord.Z5 : ord.Y5, false));
        } catch (Exception e) {
            mk4.g(e, true);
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
                lc2 lc2Var = new lc2(this, this, getParentActivity(), getResourceProvider(), ord.u0(ord.A6, getResourceProvider()));
                this.b = lc2Var;
                lc2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                qsd.h(ord.X5, null, this.b);
                this.c.addView(this.b, tzg.e(-1, -2, 80));
                bg0 bg0Var = new bg0(getParentActivity(), getResourceProvider());
                this.d = bg0Var;
                bg0Var.setOnBackspace(new gc2(this, b));
                this.c.addView(this.d, tzg.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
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
        int v0 = ord.v0(null, z3 ? ord.Z5 : ord.Y5, false);
        lod lodVar = this.e;
        if (!z2) {
            qsd.h(z3 ? ord.Z5 : ord.Y5, null, lodVar);
        } else if (z3) {
            lodVar.b(v0, true);
        } else {
            lodVar.setBackgroundColorAnimatedReverse(v0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93.f).setListener(new k01(this, (byte) 25)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(d93.f).start();
            this.I.post(new fc2(this, b));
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
                    mm9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                pia piaVar = this.b.t0;
                if (piaVar != null) {
                    piaVar.f();
                }
                m0(false);
            }
        }
    }

    public final void r0(float f) {
        float a = x0h.a(f, 0.0f, 1.0f);
        me meVar = this.c;
        if (meVar != null && this.w != null) {
            meVar.setTranslationY((1.0f - a) * meVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        lod lodVar = this.r;
        boolean z = lodVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            lodVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            ao aoVar = (ao) linkedHashMap.remove(-1L);
            if (aoVar != null) {
                aoVar.setRemoved(new v02(this, aoVar, (byte) 22));
            }
            k0(aoVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            lodVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                mc2 mc2Var = new mc2(this);
                mc2Var.cacheType = pn.f();
                mc2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, mc2Var);
                spannableString.setSpan(mc2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(mc2Var);
            } catch (Exception e) {
                mk4.g(e, true);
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
            this.H.setColor(ord.u0(ord.X5, this.resourceProvider));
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
        cee ceeVar = this.I;
        t26 t26Var = this.mSystemInsets;
        wi0.i(ceeVar, t26Var.b, t26Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
