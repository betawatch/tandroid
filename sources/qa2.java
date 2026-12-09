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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qa2 extends e implements zu7 {
    public final Paint E;
    public gic F;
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
    public nn0 R;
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
    public oa2 b;
    public final ia2 b0;
    public kd c;
    public re0 d;
    public ktb e;
    public wtb f;
    public na2 h;
    public mva n;
    public ktb r;
    public bjc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public qa2(long j, TLRPC.ChatFull chatFull) {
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
        this.b0 = new ia2(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(bn bnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(bnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            bn[] bnVarArr = (bn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), bn.class);
            for (bn bnVar2 : bnVarArr) {
                bnVar2.setAnimateChanges();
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
        this.simpleActionBar.setTitle(kh6.M0(2131746053, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 23));
        final byte b = 0;
        gic gicVar = new gic(this, new ka2(this, b), null, null);
        this.F = gicVar;
        gicVar.setSections(true);
        this.F.setSectionsDrawBackground(true);
        pu puVar = new pu(this, context);
        puVar.setFocusableInTouchMode(true);
        puVar.requestFocus();
        ktb ktbVar = new ktb(context);
        this.e = ktbVar;
        ktbVar.setHeight(56);
        ktb ktbVar2 = this.e;
        lxb.h(ktbVar2.e.h ? nwb.f6 : nwb.e6, null, ktbVar2);
        this.e.setTypeface(bm.o());
        this.e.d(nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: la2
            public final /* synthetic */ qa2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ktb ktbVar3;
                byte b2 = b;
                boolean z2 = false;
                byte b3 = 2;
                qa2 qa2Var = this.b;
                switch (b2) {
                    case 0:
                        if (qa2Var.e.e.h && (ktbVar3 = qa2Var.r) != null && ktbVar3.e.h) {
                            qa2Var.k0();
                        }
                        if (!qa2Var.e.e.h) {
                            z2 = qa2Var.a;
                            b3 = 1;
                        }
                        qa2Var.i0(b3, z2, true);
                        break;
                    case 1:
                        qa2Var.k0();
                        break;
                    default:
                        if (!qa2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = qa2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i4 = tL_premium_boostsStatus.level;
                                int i5 = qa2Var.Y;
                                if (i4 < i5) {
                                    ed9.f(-qa2Var.T, i5, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            ktb ktbVar4 = qa2Var.r;
                            Boolean valueOf = (ktbVar4 == null || !qa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ktbVar4.e.h);
                            qa2Var.s.setLoading(true);
                            qa2Var.N = qa2Var.Z;
                            xi7 messagesController = qa2Var.getMessagesController();
                            long j = qa2Var.T;
                            int i6 = qa2Var.Z;
                            ArrayList h0 = qa2Var.h0(false);
                            int i7 = qa2Var.V;
                            qa2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new ja2(qa2Var, b3), new ia2(qa2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        wtb wtbVar = new wtb(12, this.resourceProvider, context);
        this.f = wtbVar;
        ic6 textView = wtbVar.getTextView();
        int i4 = nwb.B6;
        lxb.X(textView, i4, null);
        this.f.setTopPadding(12);
        byte b2 = 16;
        this.f.setBottomPadding(16);
        this.f.setText(kh6.M0(2131746075, null));
        zk5 zk5Var = new zk5(context);
        zk5Var.setText(kh6.M0(2131753744, null));
        lxb.h(nwb.d6, null, zk5Var);
        zk5Var.setTextSize(15.0f);
        zk5Var.setTopMargin(14);
        b0(zk5Var, false);
        iwb resourceProvider = getResourceProvider();
        int i5 = this.O;
        na2 na2Var = new na2(this, context, resourceProvider, i5);
        this.h = na2Var;
        byte b3 = 3;
        na2Var.setOnFocused(new ia2(this, b3));
        b0(this.h, false);
        wtb wtbVar2 = new wtb(12, this.resourceProvider, context);
        lxb.X(wtbVar2.getTextView(), i4, null);
        wtbVar2.setText(bm.Q2(kh6.M0(2131746072, null), nwb.Xc, 0, new ia2(this, (byte) 4), getResourceProvider()));
        b0(wtbVar2, true);
        zk5 zk5Var2 = new zk5(context, this.resourceProvider);
        zk5Var2.setText(kh6.M0(2131748402, null));
        b0(zk5Var2, false);
        this.n = new mva(context, this.resourceProvider);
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
        mva mvaVar = this.n;
        int f = getMessagesController().n4.u3.f();
        lva lvaVar = new lva();
        lvaVar.a = 1;
        lvaVar.b = f;
        lvaVar.e = new zma((byte) 8);
        mvaVar.d(i, lvaVar, new ja2(this, b3));
        b0(this.n, false);
        wtb wtbVar3 = new wtb(12, this.resourceProvider, context);
        wtbVar3.setTopPadding(12);
        wtbVar3.setBottomPadding(16);
        wtbVar3.setText(kh6.M0(2131748401, null));
        b0(wtbVar3, true);
        if (chatFull.paid_media_allowed) {
            ktb ktbVar3 = new ktb(context);
            this.r = ktbVar3;
            ktbVar3.f(kh6.M0(2131752376, null), false, false);
            b0(this.r, false);
            final byte b4 = 1;
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: la2
                public final /* synthetic */ qa2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ktb ktbVar32;
                    byte b22 = b4;
                    boolean z2 = false;
                    byte b32 = 2;
                    qa2 qa2Var = this.b;
                    switch (b22) {
                        case 0:
                            if (qa2Var.e.e.h && (ktbVar32 = qa2Var.r) != null && ktbVar32.e.h) {
                                qa2Var.k0();
                            }
                            if (!qa2Var.e.e.h) {
                                z2 = qa2Var.a;
                                b32 = 1;
                            }
                            qa2Var.i0(b32, z2, true);
                            break;
                        case 1:
                            qa2Var.k0();
                            break;
                        default:
                            if (!qa2Var.s.R) {
                                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = qa2Var.X;
                                if (tL_premium_boostsStatus != null) {
                                    int i42 = tL_premium_boostsStatus.level;
                                    int i52 = qa2Var.Y;
                                    if (i42 < i52) {
                                        ed9.f(-qa2Var.T, i52, tL_premium_boostsStatus);
                                        break;
                                    }
                                }
                                ktb ktbVar4 = qa2Var.r;
                                Boolean valueOf = (ktbVar4 == null || !qa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ktbVar4.e.h);
                                qa2Var.s.setLoading(true);
                                qa2Var.N = qa2Var.Z;
                                xi7 messagesController = qa2Var.getMessagesController();
                                long j = qa2Var.T;
                                int i6 = qa2Var.Z;
                                ArrayList h0 = qa2Var.h0(false);
                                int i7 = qa2Var.V;
                                qa2Var.U = i7;
                                messagesController.U4(j, i6, h0, i7, valueOf, new ja2(qa2Var, b32), new ia2(qa2Var, (byte) 2));
                                break;
                            }
                            break;
                    }
                }
            });
            wtb wtbVar4 = new wtb(12, this.resourceProvider, context);
            lxb.X(wtbVar4.getTextView(), i4, null);
            wtbVar4.setTopPadding(12);
            wtbVar4.setBottomPadding(70);
            wtbVar4.setText(bm.a4(kh6.M0(2131752375, null), new ia2(this, (byte) 5)));
            b0(wtbVar4, true);
        } else {
            wtbVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        lxb.s(this.x, nwb.a7, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, k1f.e(-1, -1, dv7.D1));
        bjc bjcVar = new bjc(getResourceProvider(), context, true);
        this.s = bjcVar;
        bjcVar.f();
        bjc bjcVar2 = this.s;
        bjcVar2.getClass();
        bjcVar2.i(new SpannableStringBuilder(kh6.M0(2131746054, null)), false, true);
        bjcVar2.m0 = new SpannableStringBuilder("l");
        wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
        wo2Var.n = 1;
        bjcVar2.m0.setSpan(wo2Var, 0, 1, 33);
        final byte b5 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: la2
            public final /* synthetic */ qa2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ktb ktbVar32;
                byte b22 = b5;
                boolean z2 = false;
                byte b32 = 2;
                qa2 qa2Var = this.b;
                switch (b22) {
                    case 0:
                        if (qa2Var.e.e.h && (ktbVar32 = qa2Var.r) != null && ktbVar32.e.h) {
                            qa2Var.k0();
                        }
                        if (!qa2Var.e.e.h) {
                            z2 = qa2Var.a;
                            b32 = 1;
                        }
                        qa2Var.i0(b32, z2, true);
                        break;
                    case 1:
                        qa2Var.k0();
                        break;
                    default:
                        if (!qa2Var.s.R) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = qa2Var.X;
                            if (tL_premium_boostsStatus != null) {
                                int i42 = tL_premium_boostsStatus.level;
                                int i52 = qa2Var.Y;
                                if (i42 < i52) {
                                    ed9.f(-qa2Var.T, i52, tL_premium_boostsStatus);
                                    break;
                                }
                            }
                            ktb ktbVar4 = qa2Var.r;
                            Boolean valueOf = (ktbVar4 == null || !qa2Var.S.paid_media_allowed) ? null : Boolean.valueOf(ktbVar4.e.h);
                            qa2Var.s.setLoading(true);
                            qa2Var.N = qa2Var.Z;
                            xi7 messagesController = qa2Var.getMessagesController();
                            long j = qa2Var.T;
                            int i6 = qa2Var.Z;
                            ArrayList h0 = qa2Var.h0(false);
                            int i7 = qa2Var.V;
                            qa2Var.U = i7;
                            messagesController.U4(j, i6, h0, i7, valueOf, new ja2(qa2Var, b32), new ia2(qa2Var, (byte) 2));
                            break;
                        }
                        break;
                }
            }
        });
        puVar.addView(this.F);
        puVar.addView(this.w, k1f.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, k1f.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        l0();
        kd kdVar = new kd(this, context);
        this.c = kdVar;
        kdVar.setVisibility(4);
        puVar.addView(this.c, k1f.e(-1, -2, 80));
        this.R = new nn0(0, new xu9(this, b2), t63.f, 350L, false);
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
                            oa2 oa2Var = this.b;
                            i3 = i7;
                            bn e = ed9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                            linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                            arrayList.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                            SpannableString spannableString = new SpannableString("e");
                            arrayList2 = arrayList6;
                            spannableString.setSpan(e, 0, spannableString.length(), 33);
                            spannableStringBuilder2.append((CharSequence) spannableString);
                            if (oa2Var != null) {
                                oa2Var.x(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                            ed9.a(tL_availableReaction, linkedHashMap4, arrayList5, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
                        ed9.a((TLRPC.TL_availableReaction) obj, linkedHashMap, arrayList8, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
            this.e.f(kh6.M0(2131751111, null), (this.Z == i2 || this.a) ? z : false, false);
            this.h.K();
            if (chatFull.paid_media_allowed && chatFull.paid_reactions_available) {
                k0();
            }
            this.K.putAll(linkedHashMap);
            this.M = this.a;
            this.N = this.Z;
            this.fragmentView = puVar;
            return puVar;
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
            ed9.a((TLRPC.TL_availableReaction) obj2, linkedHashMap2, arrayList9, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(kh6.M0(2131751111, null), (this.Z == i2 || this.a) ? z : false, false);
        this.h.K();
        if (chatFull.paid_media_allowed) {
            k0();
        }
        this.K.putAll(linkedHashMap);
        this.M = this.a;
        this.N = this.Z;
        this.fragmentView = puVar;
        return puVar;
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
            String M0 = kh6.M0(2131743423, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131746073, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(kh6.M0(2131754201, "ApplyTheme"), new vd(this) { // from class: ha2
                public final /* synthetic */ qa2 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i) {
                    byte b3 = b2;
                    qa2 qa2Var = this.b;
                    switch (b3) {
                        case 0:
                            qa2Var.s.performClick();
                            break;
                        default:
                            qa2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131751364, null), new vd(this) { // from class: ha2
                public final /* synthetic */ qa2 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void m(de deVar2, int i) {
                    byte b3 = b;
                    qa2 qa2Var = this.b;
                    switch (b3) {
                        case 0:
                            qa2Var.s.performClick();
                            break;
                        default:
                            qa2Var.finishFragment();
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.A1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var == null || jq5Var.getLastFragment() != this) {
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
            m41.b0(this).Q(R.raw.chats_infotip, 36, bm.V2(kh6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            dv7.e().k(dv7.l1, 512);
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
        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, bn.class);
        for (bn bnVar : bnVarArr) {
            this.I.remove(Long.valueOf(bnVar.documentId));
            this.J.remove(Long.valueOf(bnVar.documentId));
            this.b.A(Long.valueOf(bnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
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
        int x0 = nwb.x0(null, z3 ? nwb.f6 : nwb.e6, false);
        ktb ktbVar = this.e;
        if (!z2) {
            lxb.h(z3 ? nwb.f6 : nwb.e6, null, ktbVar);
        } else if (z3) {
            ktbVar.b(x0, true);
        } else {
            ktbVar.setBackgroundColorAnimatedReverse(x0);
        }
        this.Z = i;
        if (i != 1 && i != 0 && !z) {
            if (!z2) {
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(false);
                return;
            } else {
                f0();
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63.f).setListener(new l91((Object) this, (byte) 22)).start();
                this.h.setFocusableInTouchMode(false);
                this.F.h3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.F.h3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(t63.f).start();
            this.F.post(new ia2(this, b));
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
                    ed9.a((TLRPC.TL_availableReaction) arrayList.get(i3), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.O) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                k8a k8aVar = this.b.q0;
                if (k8aVar != null) {
                    k8aVar.f();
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
        float a = r2f.a(f, 0.0f, 1.0f);
        kd kdVar = this.c;
        if (kdVar != null && this.w != null) {
            kdVar.setTranslationY((1.0f - a) * kdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        ktb ktbVar = this.r;
        boolean z = ktbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            ktbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            bn bnVar = (bn) linkedHashMap.remove(-1L);
            if (bnVar != null) {
                bnVar.setRemoved(new kz1(this, bnVar, (byte) 22));
            }
            c0(bnVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            ktbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                pa2 pa2Var = new pa2(this);
                pa2Var.cacheType = qm.f();
                pa2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, pa2Var);
                spannableString.setSpan(pa2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(pa2Var);
            } catch (Exception e) {
                mf4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        if (this.w == null || this.s == null) {
            return;
        }
        nn0 nn0Var = this.R;
        int round = Math.round((1.0f - (nn0Var != null ? nn0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = bm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = bm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(nwb.w0(nwb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        if (this.F == null) {
            return;
        }
        nn0 nn0Var = this.R;
        int X1 = bm.X1(nn0Var != null ? nn0Var.e : 0.0f, bm.M(72.0f), bm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        gic gicVar = this.F;
        yv5 yv5Var = this.mSystemInsets;
        nh0.i(gicVar, yv5Var.b, yv5Var.d, a.getCurrentActionBarHeight(), X1);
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
        xi7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        byte b = 0;
        if (M0 == null) {
            TLRPC.Chat Q = ml7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new ja2(this, b));
            getNotificationCenter().b(this, dv7.a5);
            this.L.addAll(getMediaDataController().n);
            dv7.e().k(dv7.l1, 512);
            getNotificationCenter().b(this, dv7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, dv7.a5);
        getNotificationCenter().n(this, dv7.A1);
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
                bm.g3(new ia2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ktb ktbVar = this.e;
            if (ktbVar == null || !(ktbVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            ktb ktbVar2 = this.e;
            ktbVar2.setBackgroundColor(nwb.x0(null, ktbVar2.e.h ? nwb.f6 : nwb.e6, false));
        } catch (Exception e) {
            mf4.g(e, true);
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
                oa2 oa2Var = new oa2(this, this, getParentActivity(), getResourceProvider(), nwb.w0(nwb.G6, getResourceProvider()));
                this.b = oa2Var;
                oa2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                lxb.h(nwb.d6, null, this.b);
                this.c.addView(this.b, k1f.e(-1, -2, 80));
                re0 re0Var = new re0(getParentActivity(), getResourceProvider());
                this.d = re0Var;
                re0Var.setOnBackspace(new ja2(this, b));
                this.c.addView(this.d, k1f.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.x((Long) obj, false);
                }
            }
            bm.g3(new vc((byte) 22), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
