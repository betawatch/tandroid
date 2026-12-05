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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ha2 extends e implements nt7 {
    public final Paint E;
    public fhc F;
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
    public fa2 b;
    public final z92 b0;
    public hd c;
    public he0 d;
    public hsb e;
    public tsb f;
    public ea2 h;
    public gua n;
    public hsb r;
    public bic s;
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
        this.O = getMessagesController().n4.d2.f();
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

    /* JADX WARN: Removed duplicated region for block: B:51:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03f9 A[EDGE_INSN: B:54:0x03f9->B:55:0x03f9 BREAK  A[LOOP:1: B:42:0x0355->B:53:0x0355], SYNTHETIC] */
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
        this.simpleActionBar.setTitle(ag6.M0(2131746061, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 23));
        final byte b = 0;
        fhc fhcVar = new fhc(this, new ba2(this, b), null, null);
        this.F = fhcVar;
        fhcVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        fu fuVar = new fu(this, context);
        fuVar.setFocusableInTouchMode(true);
        fuVar.requestFocus();
        hsb hsbVar = new hsb(context);
        this.e = hsbVar;
        hsbVar.setHeight(56);
        hsb hsbVar2 = this.e;
        jwb.h(hsbVar2.e.h ? lvb.f6 : lvb.e6, null, hsbVar2);
        this.e.setTypeface(pl.o());
        this.e.d(lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
            public final /* synthetic */ ha2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hsb hsbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                ha2 ha2Var = this.b;
                switch (b2) {
                    case 0:
                        if (ha2Var.e.e.h && (hsbVar3 = ha2Var.r) != null && hsbVar3.e.h) {
                            ha2Var.k0();
                        }
                        if (!ha2Var.e.e.h) {
                            z2 = ha2Var.a;
                            b3 = 1;
                        }
                        ha2Var.i0(b3, z2, true);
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
                                    qb9.f(-ha2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            hsb hsbVar4 = ha2Var.r;
                            Boolean valueOf = (hsbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(hsbVar4.e.h);
                            ha2Var.s.setLoading(true);
                            ha2Var.N = ha2Var.Z;
                            kh7 messagesController = ha2Var.getMessagesController();
                            long j = ha2Var.T;
                            int i6 = ha2Var.Z;
                            ArrayList h0 = ha2Var.h0(false);
                            int i7 = ha2Var.V;
                            ha2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b3), new z92(ha2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        tsb tsbVar = new tsb(12, this.resourceProvider, context);
        this.f = tsbVar;
        ya6 textView = tsbVar.getTextView();
        int i4 = lvb.B6;
        jwb.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(ag6.M0(2131746083, null));
        pj5 pj5Var = new pj5(context);
        pj5Var.setText(ag6.M0(2131753744, null));
        jwb.h(lvb.d6, null, pj5Var);
        pj5Var.setTextSize(15.0f);
        pj5Var.setTopMargin(14);
        b0(pj5Var, false);
        hvb resourceProvider = getResourceProvider();
        int i5 = this.O;
        ea2 ea2Var = new ea2(this, context, resourceProvider, i5);
        this.h = ea2Var;
        byte b2 = 3;
        ea2Var.setOnFocused(new z92(this, b2));
        b0(this.h, false);
        tsb tsbVar2 = new tsb(12, this.resourceProvider, context);
        jwb.X(tsbVar2.getTextView(), i4, null);
        tsbVar2.setText(pl.P2(ag6.M0(2131746080, null), lvb.Xc, 0, new z92(this, (byte) 4), getResourceProvider()));
        b0(tsbVar2, true);
        pj5 pj5Var2 = new pj5(context, this.resourceProvider);
        pj5Var2.setText(ag6.M0(2131748410, null));
        b0(pj5Var2, false);
        this.n = new gua(context, this.resourceProvider);
        TLRPC.ChatFull chatFull = this.S;
        if (!(chatFull instanceof TLRPC.TL_chatFull) ? (chatFull.flags2 & TLObject.FLAG_13) != 0 : (chatFull.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().n4.u3.f();
            this.V = i;
            this.U = i;
        } else {
            i = chatFull.reactions_limit;
            this.V = i;
            this.U = i;
        }
        gua guaVar = this.n;
        int f = getMessagesController().n4.u3.f();
        fua fuaVar = new fua();
        fuaVar.a = 1;
        fuaVar.b = f;
        fuaVar.e = new rla((byte) 9);
        guaVar.d(i, fuaVar, new aa2(this, b2));
        b0(this.n, false);
        tsb tsbVar3 = new tsb(12, this.resourceProvider, context);
        tsbVar3.setTopPadding(12);
        tsbVar3.setBottomPadding(16);
        tsbVar3.setText(ag6.M0(2131748409, null));
        b0(tsbVar3, true);
        if (chatFull.paid_media_allowed) {
            hsb hsbVar3 = new hsb(context);
            this.r = hsbVar3;
            hsbVar3.f(ag6.M0(2131752375, null), false, false);
            b0(this.r, false);
            final byte b3 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    hsb hsbVar32;
                    byte b22 = b3;
                    boolean z2 = false;
                    byte b32 = 2;
                    ha2 ha2Var = this.b;
                    switch (b22) {
                        case 0:
                            if (ha2Var.e.e.h && (hsbVar32 = ha2Var.r) != null && hsbVar32.e.h) {
                                ha2Var.k0();
                            }
                            if (!ha2Var.e.e.h) {
                                z2 = ha2Var.a;
                                b32 = 1;
                            }
                            ha2Var.i0(b32, z2, true);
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
                                        qb9.f(-ha2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                hsb hsbVar4 = ha2Var.r;
                                Boolean valueOf = (hsbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(hsbVar4.e.h);
                                ha2Var.s.setLoading(true);
                                ha2Var.N = ha2Var.Z;
                                kh7 messagesController = ha2Var.getMessagesController();
                                long j = ha2Var.T;
                                int i6 = ha2Var.Z;
                                ArrayList h0 = ha2Var.h0(false);
                                int i7 = ha2Var.V;
                                ha2Var.U = i7;
                                messagesController.U4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b32), new z92(ha2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            tsb tsbVar4 = new tsb(12, this.resourceProvider, context);
            jwb.X(tsbVar4.getTextView(), i4, null);
            tsbVar4.setTopPadding(12);
            tsbVar4.setBottomPadding(70);
            tsbVar4.setText(pl.Z3(ag6.M0(2131752374, null), new z92(this, (byte) 5)));
            b0(tsbVar4, true);
        } else {
            tsbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        jwb.s(this.x, lvb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, j0f.e(-1, -1, rt7.D1));
        bic bicVar = new bic(getResourceProvider(), context, true);
        this.s = bicVar;
        bicVar.f();
        bic bicVar2 = this.s;
        bicVar2.getClass();
        bicVar2.i(new SpannableStringBuilder(ag6.M0(2131746062, null)), false, true);
        bicVar2.m0 = new SpannableStringBuilder("l");
        no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
        no2Var.n = 1;
        bicVar2.m0.setSpan(no2Var, 0, 1, 33);
        final byte b4 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ca2
            public final /* synthetic */ ha2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hsb hsbVar32;
                byte b22 = b4;
                boolean z2 = false;
                byte b32 = 2;
                ha2 ha2Var = this.b;
                switch (b22) {
                    case 0:
                        if (ha2Var.e.e.h && (hsbVar32 = ha2Var.r) != null && hsbVar32.e.h) {
                            ha2Var.k0();
                        }
                        if (!ha2Var.e.e.h) {
                            z2 = ha2Var.a;
                            b32 = 1;
                        }
                        ha2Var.i0(b32, z2, true);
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
                                    qb9.f(-ha2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            hsb hsbVar4 = ha2Var.r;
                            Boolean valueOf = (hsbVar4 == null || !ha2Var.S.paid_media_allowed) ? null : Boolean.valueOf(hsbVar4.e.h);
                            ha2Var.s.setLoading(true);
                            ha2Var.N = ha2Var.Z;
                            kh7 messagesController = ha2Var.getMessagesController();
                            long j = ha2Var.T;
                            int i6 = ha2Var.Z;
                            ArrayList h0 = ha2Var.h0(false);
                            int i7 = ha2Var.V;
                            ha2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new aa2(ha2Var, b32), new z92(ha2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        fuVar.addView(this.F);
        fuVar.addView(this.w, j0f.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, j0f.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        hd hdVar = new hd(this, context);
        this.c = hdVar;
        hdVar.setVisibility(4);
        fuVar.addView(this.c, j0f.e(-1, -2, 80));
        this.R = new dn0(0, new p35(this), j63.f, 350L, false);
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
                            fa2 fa2Var = this.b;
                            i3 = i7;
                            pm e = qb9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (fa2Var != null) {
                                fa2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                            qb9.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                        qb9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
            this.e.f(ag6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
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
            qb9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(ag6.M0(2131751110, null), (this.Z == i2 || this.a) ? z : false, false);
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
            String M0 = ag6.M0(2131743431, "UnsavedChanges");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131746081, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(ag6.M0(2131754201, "ApplyTheme"), new nd(this) { // from class: y92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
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
            alertDialog$Builder.g(ag6.M0(2131751363, null), new nd(this) { // from class: y92
                public final /* synthetic */ ha2 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            zo5 zo5Var = this.parentLayout;
            if (zo5Var == null || zo5Var.getLastFragment() != this) {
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
            c41.b0(this).Q(R.raw.chats_infotip, 36, pl.U2(ag6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            rt7.e().k(rt7.l1, 512);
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
    public final td9 getListViewForSimpleGlass() {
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
        int w0 = lvb.w0(null, z3 ? lvb.f6 : lvb.e6, false);
        hsb hsbVar = this.e;
        if (!z2) {
            jwb.h(z3 ? lvb.f6 : lvb.e6, null, hsbVar);
        } else if (z3) {
            hsbVar.b(w0, true);
        } else {
            hsbVar.setBackgroundColorAnimatedReverse(w0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63.f).setListener(new a91((Object) this, (byte) 22)).start();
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
                    qb9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                f7a f7aVar = this.b.q0;
                if (f7aVar != null) {
                    f7aVar.f();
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
        float a = p1f.a(f, 0.0f, 1.0f);
        hd hdVar = this.c;
        if (hdVar != null && this.w != null) {
            hdVar.setTranslationY((1.0f - a) * hdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        hsb hsbVar = this.r;
        boolean z = hsbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            hsbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            pm pmVar = (pm) linkedHashMap.remove(-1L);
            if (pmVar != null) {
                pmVar.setRemoved(new fz1(this, pmVar, (byte) 21));
            }
            c0(pmVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            hsbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ga2 ga2Var = new ga2(this);
                ga2Var.cacheType = em.f();
                ga2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ga2Var);
                spannableString.setSpan(ga2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(ga2Var);
            } catch (Exception e) {
                ef4.g(e, true);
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
            this.E.setColor(lvb.v0(lvb.d6, this.resourceProvider));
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
        fhc fhcVar = this.F;
        nu5 nu5Var = this.mSystemInsets;
        dh0.i(fhcVar, nu5Var.b, nu5Var.d, a.getCurrentActionBarHeight(), W1);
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
        kh7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = ak7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new aa2(this, b));
            getNotificationCenter().b(this, rt7.a5);
            this.L.addAll(getMediaDataController().n);
            rt7.e().k(rt7.l1, 512);
            getNotificationCenter().b(this, rt7.A1);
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
        getNotificationCenter().n(this, rt7.a5);
        getNotificationCenter().n(this, rt7.A1);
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
                pl.f3(new z92(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            hsb hsbVar = this.e;
            if (hsbVar == null || !(hsbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            hsb hsbVar2 = this.e;
            hsbVar2.setBackgroundColor(lvb.w0(null, hsbVar2.e.h ? lvb.f6 : lvb.e6, false));
        } catch (Exception e) {
            ef4.g(e, true);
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
                fa2 fa2Var = new fa2(this, this, getParentActivity(), getResourceProvider(), lvb.v0(lvb.G6, getResourceProvider()));
                this.b = fa2Var;
                fa2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                jwb.h(lvb.d6, null, this.b);
                this.c.addView(this.b, j0f.e(-1, -2, 80));
                he0 he0Var = new he0(getParentActivity(), getResourceProvider());
                this.d = he0Var;
                he0Var.setOnBackspace(new aa2(this, b));
                this.c.addView(this.d, j0f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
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
