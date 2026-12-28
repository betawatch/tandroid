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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class la2 extends e implements uv7 {
    public final Paint H;
    public t4f I;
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
    public fo0 U;
    public final vub V;
    public final long W;
    public int X;
    public int Y;
    public tub Z;
    public boolean a;
    public ahd a0;
    public ja2 b;
    public int b0;
    public ie c;
    public int c0;
    public if0 d;
    public boolean d0;
    public xfe e;
    public final da2 e0;
    public jge f;
    public ia2 h;
    public eva n;
    public xfe r;
    public q5f s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public la2(long j, vub vubVar) {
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
        this.e0 = new da2(this, (byte) 1);
        this.W = j;
        this.V = vubVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (l0(true)) {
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
        ArrayList<TLRPC.Reaction> arrayList;
        SpannableStringBuilder spannableStringBuilder3;
        final byte b = 1;
        setHasOwnBackground(true);
        TLRPC.Document document = null;
        this.simpleActionBar.setTitle(ki6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 24));
        final byte b2 = 0;
        t4f t4fVar = new t4f(this, new fa2(this, b2), null, null);
        this.I = t4fVar;
        t4fVar.setSections(true);
        this.I.setSectionsDrawBackground(true);
        u6a u6aVar = new u6a(this, context);
        u6aVar.setFocusableInTouchMode(true);
        u6aVar.requestFocus();
        xfe xfeVar = new xfe(context);
        this.e = xfeVar;
        xfeVar.setHeight(56);
        xfe xfeVar2 = this.e;
        cke.h(xfeVar2.e.h ? aje.Z5 : aje.Y5, null, xfeVar2);
        this.e.setTypeface(nm.o());
        this.e.d(aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ga2
            public final /* synthetic */ la2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xfe xfeVar3;
                byte b3 = b2;
                byte b4 = 2;
                boolean z2 = false;
                la2 la2Var = this.b;
                switch (b3) {
                    case 0:
                        if (la2Var.e.e.h && (xfeVar3 = la2Var.r) != null && xfeVar3.e.h) {
                            la2Var.s0();
                        }
                        if (!la2Var.e.e.h) {
                            z2 = la2Var.a;
                            b4 = 1;
                        }
                        la2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        la2Var.s0();
                        break;
                    default:
                        if (!la2Var.s.U) {
                            ahd ahdVar = la2Var.a0;
                            if (ahdVar != null) {
                                int i4 = ahdVar.level;
                                int i5 = la2Var.b0;
                                if (i4 < i5) {
                                    ld9.f(-la2Var.W, i5, ahdVar);
                                    break;
                                }
                            }
                            xfe xfeVar4 = la2Var.r;
                            Boolean valueOf = (xfeVar4 == null || !la2Var.V.paid_media_allowed) ? null : Boolean.valueOf(xfeVar4.e.h);
                            la2Var.s.setLoading(true);
                            la2Var.Q = la2Var.c0;
                            gj7 messagesController = la2Var.getMessagesController();
                            long j = la2Var.W;
                            int i6 = la2Var.c0;
                            ArrayList p0 = la2Var.p0(false);
                            int i7 = la2Var.Y;
                            la2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new ea2(la2Var, b4), new da2(la2Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        jge jgeVar = new jge(12, this.resourceProvider, context);
        this.f = jgeVar;
        kd6 textView = jgeVar.getTextView();
        int i4 = aje.v6;
        cke.X(textView, i4, null);
        this.f.setTopPadding(12);
        this.f.setBottomPadding(16);
        this.f.setText(ki6.M0(2131745973, null));
        zl5 zl5Var = new zl5(context);
        zl5Var.setText(ki6.M0(2131753713, null));
        cke.h(aje.X5, null, zl5Var);
        zl5Var.setTextSize(15.0f);
        zl5Var.setTopMargin(14);
        j0(zl5Var, false);
        wie resourceProvider = getResourceProvider();
        int i5 = this.R;
        ia2 ia2Var = new ia2(this, context, resourceProvider, i5);
        this.h = ia2Var;
        ia2Var.setOnFocused(new da2(this, (byte) 4));
        j0(this.h, false);
        jge jgeVar2 = new jge(12, this.resourceProvider, context);
        cke.X(jgeVar2.getTextView(), i4, null);
        jgeVar2.setText(nm.S2(ki6.M0(2131745970, null), aje.Rc, 0, new da2(this, (byte) 5), getResourceProvider()));
        j0(jgeVar2, true);
        zl5 zl5Var2 = new zl5(context, this.resourceProvider);
        zl5Var2.setText(ki6.M0(2131748306, null));
        j0(zl5Var2, false);
        this.n = new eva(context, this.resourceProvider);
        vub vubVar = this.V;
        if (!(vubVar instanceof qvb) ? (vubVar.flags2 & TLObject.FLAG_13) != 0 : (vubVar.flags & TLObject.FLAG_20) != 0) {
            i = getMessagesController().r4.z3.f();
            this.Y = i;
            this.X = i;
        } else {
            i = vubVar.reactions_limit;
            this.Y = i;
            this.X = i;
        }
        eva evaVar = this.n;
        int f = getMessagesController().r4.z3.f();
        dva dvaVar = new dva();
        dvaVar.a = 1;
        dvaVar.b = f;
        dvaVar.e = new t6a((byte) 16);
        evaVar.d(i, dvaVar, new ea2(this, (byte) 3));
        j0(this.n, false);
        jge jgeVar3 = new jge(12, this.resourceProvider, context);
        jgeVar3.setTopPadding(12);
        jgeVar3.setBottomPadding(16);
        jgeVar3.setText(ki6.M0(2131748305, null));
        j0(jgeVar3, true);
        if (vubVar.paid_media_allowed) {
            xfe xfeVar3 = new xfe(context);
            this.r = xfeVar3;
            xfeVar3.f(ki6.M0(2131752342, null), false, false);
            j0(this.r, false);
            this.r.setOnClickListener(new View.OnClickListener(this) { // from class: ga2
                public final /* synthetic */ la2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xfe xfeVar32;
                    byte b3 = b;
                    byte b4 = 2;
                    boolean z2 = false;
                    la2 la2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (la2Var.e.e.h && (xfeVar32 = la2Var.r) != null && xfeVar32.e.h) {
                                la2Var.s0();
                            }
                            if (!la2Var.e.e.h) {
                                z2 = la2Var.a;
                                b4 = 1;
                            }
                            la2Var.q0(b4, z2, true);
                            break;
                        case 1:
                            la2Var.s0();
                            break;
                        default:
                            if (!la2Var.s.U) {
                                ahd ahdVar = la2Var.a0;
                                if (ahdVar != null) {
                                    int i42 = ahdVar.level;
                                    int i52 = la2Var.b0;
                                    if (i42 < i52) {
                                        ld9.f(-la2Var.W, i52, ahdVar);
                                        break;
                                    }
                                }
                                xfe xfeVar4 = la2Var.r;
                                Boolean valueOf = (xfeVar4 == null || !la2Var.V.paid_media_allowed) ? null : Boolean.valueOf(xfeVar4.e.h);
                                la2Var.s.setLoading(true);
                                la2Var.Q = la2Var.c0;
                                gj7 messagesController = la2Var.getMessagesController();
                                long j = la2Var.W;
                                int i6 = la2Var.c0;
                                ArrayList p0 = la2Var.p0(false);
                                int i7 = la2Var.Y;
                                la2Var.X = i7;
                                messagesController.a5(j, i6, p0, i7, valueOf, new ea2(la2Var, b4), new da2(la2Var, (byte) 3));
                                break;
                            }
                            break;
                    }
                }
            });
            jge jgeVar4 = new jge(12, this.resourceProvider, context);
            cke.X(jgeVar4.getTextView(), i4, null);
            jgeVar4.setTopPadding(12);
            jgeVar4.setBottomPadding(70);
            jgeVar4.setText(nm.d4(ki6.M0(2131752341, null), new da2(this, (byte) 6)));
            j0(jgeVar4, true);
        } else {
            jgeVar3.setBottomPadding(70);
        }
        this.w = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        imageView.setImageResource(R.drawable.gradient_bottom);
        this.x.setScaleType(ImageView.ScaleType.FIT_XY);
        cke.s(this.x, aje.U6, this.resourceProvider, PorterDuff.Mode.SRC_ATOP);
        this.w.addView(this.x, nqh.e(-1, -1, yv7.D1));
        q5f q5fVar = new q5f(getResourceProvider(), context, true);
        this.s = q5fVar;
        q5fVar.f();
        q5f q5fVar2 = this.s;
        q5fVar2.getClass();
        q5fVar2.i(new SpannableStringBuilder(ki6.M0(2131745952, null)), false, true);
        q5fVar2.p0 = new SpannableStringBuilder("l");
        so2 so2Var = new so2(R.drawable.mini_switch_lock, 0);
        so2Var.n = 1;
        q5fVar2.p0.setSpan(so2Var, 0, 1, 33);
        final byte b3 = 2;
        this.s.setOnClickListener(new View.OnClickListener(this) { // from class: ga2
            public final /* synthetic */ la2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xfe xfeVar32;
                byte b32 = b3;
                byte b4 = 2;
                boolean z2 = false;
                la2 la2Var = this.b;
                switch (b32) {
                    case 0:
                        if (la2Var.e.e.h && (xfeVar32 = la2Var.r) != null && xfeVar32.e.h) {
                            la2Var.s0();
                        }
                        if (!la2Var.e.e.h) {
                            z2 = la2Var.a;
                            b4 = 1;
                        }
                        la2Var.q0(b4, z2, true);
                        break;
                    case 1:
                        la2Var.s0();
                        break;
                    default:
                        if (!la2Var.s.U) {
                            ahd ahdVar = la2Var.a0;
                            if (ahdVar != null) {
                                int i42 = ahdVar.level;
                                int i52 = la2Var.b0;
                                if (i42 < i52) {
                                    ld9.f(-la2Var.W, i52, ahdVar);
                                    break;
                                }
                            }
                            xfe xfeVar4 = la2Var.r;
                            Boolean valueOf = (xfeVar4 == null || !la2Var.V.paid_media_allowed) ? null : Boolean.valueOf(xfeVar4.e.h);
                            la2Var.s.setLoading(true);
                            la2Var.Q = la2Var.c0;
                            gj7 messagesController = la2Var.getMessagesController();
                            long j = la2Var.W;
                            int i6 = la2Var.c0;
                            ArrayList p0 = la2Var.p0(false);
                            int i7 = la2Var.Y;
                            la2Var.X = i7;
                            messagesController.a5(j, i6, p0, i7, valueOf, new ea2(la2Var, b4), new da2(la2Var, (byte) 3));
                            break;
                        }
                        break;
                }
            }
        });
        u6aVar.addView(this.I);
        u6aVar.addView(this.w, nqh.d(-1, 74.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        this.w.addView(this.s, nqh.d(-1, 48.0f, 80, 13.0f, 13.0f, 13.0f, 13.0f));
        t0();
        ie ieVar = new ie(this, context);
        this.c = ieVar;
        ieVar.setVisibility(4);
        u6aVar.addView(this.c, nqh.e(-1, -2, 80));
        this.U = new fo0(0, new yu9((Object) this, (byte) 22), h63.f, 350L, false);
        u0();
        v0();
        qwb qwbVar = vubVar.available_reactions;
        boolean z2 = qwbVar instanceof rwb;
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
                ld9.a((dqb) obj, linkedHashMap, arrayList3, spannableStringBuilder4, this.b, this.h.getFontMetricsInt());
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
            if (!(qwbVar instanceof twb)) {
                boolean z3 = qwbVar instanceof swb;
                if (z3 && vubVar.paid_media_allowed && vubVar.paid_reactions_available) {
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
                            ld9.a((dqb) obj2, linkedHashMap, arrayList3, spannableStringBuilder5, this.b, this.h.getFontMetricsInt());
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
                        this.e.f(ki6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                        this.h.K();
                        if (vubVar.paid_media_allowed && vubVar.paid_reactions_available) {
                            s0();
                        }
                        this.N.putAll(linkedHashMap);
                        this.P = this.a;
                        this.Q = this.c0;
                        this.fragmentView = u6aVar;
                        return u6aVar;
                    }
                    i2 = 2;
                }
                z = true;
                this.e.f(ki6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
                this.h.K();
                if (vubVar.paid_media_allowed) {
                    s0();
                }
                this.N.putAll(linkedHashMap);
                this.P = this.a;
                this.Q = this.c0;
                this.fragmentView = u6aVar;
                return u6aVar;
            }
            SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
            ArrayList<TLRPC.Reaction> arrayList4 = ((twb) qwbVar).reactions;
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
                        ja2 ja2Var = this.b;
                        i3 = i11;
                        nn e = ld9.e(document, Long.valueOf(tL_reactionCustomEmoji.document_id), this.h.getFontMetricsInt());
                        linkedHashMap.put(Long.valueOf(tL_reactionCustomEmoji.document_id), e);
                        arrayList3.add(Long.valueOf(tL_reactionCustomEmoji.document_id));
                        SpannableString spannableString = new SpannableString("e");
                        arrayList = arrayList4;
                        spannableString.setSpan(e, 0, spannableString.length(), 33);
                        spannableStringBuilder2.append((CharSequence) spannableString);
                        if (ja2Var != null) {
                            ja2Var.w(Long.valueOf(tL_reactionCustomEmoji.document_id), false);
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
                    dqb dqbVar = (dqb) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                    if (dqbVar != null) {
                        ld9.a(dqbVar, linkedHashMap, arrayList3, spannableStringBuilder6, this.b, this.h.getFontMetricsInt());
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
        this.e.f(ki6.M0(2131751076, null), (this.c0 == i2 || this.a) ? z : false, false);
        this.h.K();
        if (vubVar.paid_media_allowed) {
        }
        this.N.putAll(linkedHashMap);
        this.P = this.a;
        this.Q = this.c0;
        this.fragmentView = u6aVar;
        return u6aVar;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A1 && ((Long) objArr[0]).longValue() == (-this.W)) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var == null || jr5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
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

    public final void k0(nn nnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(nnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            nn[] nnVarArr = (nn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), nn.class);
            for (nn nnVar2 : nnVarArr) {
                nnVar2.setAnimateChanges();
            }
        }
    }

    public final boolean l0(boolean z) {
        final byte b = 1;
        boolean z2 = !this.L.keySet().equals(this.N.keySet());
        ahd ahdVar = this.a0;
        final byte b2 = 0;
        if (ahdVar != null && ahdVar.level < this.b0) {
            z2 = false;
        }
        if (this.P != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = ki6.M0(2131743284, "UnsavedChanges");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745971, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(ki6.M0(2131754169, "ApplyTheme"), new re(this) { // from class: ca2
                public final /* synthetic */ la2 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b;
                    la2 la2Var = this.b;
                    switch (b3) {
                        case 0:
                            la2Var.finishFragment();
                            break;
                        default:
                            la2Var.s.performClick();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131751329, null), new re(this) { // from class: ca2
                public final /* synthetic */ la2 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b3 = b2;
                    la2 la2Var = this.b;
                    switch (b3) {
                        case 0:
                            la2Var.finishFragment();
                            break;
                        default:
                            la2Var.s.performClick();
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
            u41.b0(this).Q(R.raw.chats_infotip, 36, nm.X2(ki6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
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
            yv7.e().k(yv7.l1, 512);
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
        nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, nn.class);
        for (nn nnVar : nnVarArr) {
            this.L.remove(Long.valueOf(nnVar.documentId));
            this.M.remove(Long.valueOf(nnVar.documentId));
            this.b.z(Long.valueOf(nnVar.documentId));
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
        gj7 messagesController = getMessagesController();
        long j = this.W;
        tub O0 = messagesController.O0(Long.valueOf(j));
        this.Z = O0;
        byte b = 0;
        if (O0 == null) {
            tub R = xl7.b0(this.currentAccount).R(j);
            this.Z = R;
            if (R != null) {
                getMessagesController().h4(this.Z, true);
            }
            return false;
        }
        if (this.V != null) {
            getMessagesController().I0().a(-j, new ea2(this, b));
            getNotificationCenter().b(this, yv7.e5);
            this.O.addAll(getMediaDataController().n);
            yv7.e().k(yv7.l1, 512);
            getNotificationCenter().b(this, yv7.A1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.e0);
        if (this.c0 == 2 && (this.Y != this.X || (this.Q != 2 && !this.P && !this.a))) {
            getMessagesController().a5(this.W, this.c0, p0(false), this.Y, null, null, null);
        }
        getNotificationCenter().n(this, yv7.e5);
        getNotificationCenter().n(this, yv7.A1);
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
                nm.i3(new da2(this, (byte) 0), 250L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xfe xfeVar = this.e;
            if (xfeVar == null || !(xfeVar.getBackground() instanceof ColorDrawable)) {
                return;
            }
            xfe xfeVar2 = this.e;
            xfeVar2.setBackgroundColor(aje.v0(null, xfeVar2.e.h ? aje.Z5 : aje.Y5, false));
        } catch (Exception e) {
            tg4.g(e, true);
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
                ja2 ja2Var = new ja2(this, this, getParentActivity(), getResourceProvider(), aje.u0(aje.A6, getResourceProvider()));
                this.b = ja2Var;
                ja2Var.setAnimationsEnabled(false);
                this.b.setClipChildren(false);
                cke.h(aje.X5, null, this.b);
                this.c.addView(this.b, nqh.e(-1, -2, 80));
                if0 if0Var = new if0(getParentActivity(), getResourceProvider());
                this.d = if0Var;
                if0Var.setOnBackspace(new ea2(this, b));
                this.c.addView(this.d, nqh.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.b.w((Long) obj, false);
                }
            }
            nm.i3(new sd((byte) 22), 200L);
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
                    dqb dqbVar = (dqb) obj2;
                    if (l.longValue() == dqbVar.activate_animation.id) {
                        TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                        tL_reactionEmoji.emoticon = dqbVar.reaction;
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
        boolean z3 = i == 1 || i == 0 || z;
        this.e.setChecked(z3);
        int v0 = aje.v0(null, z3 ? aje.Z5 : aje.Y5, false);
        xfe xfeVar = this.e;
        if (!z2) {
            cke.h(z3 ? aje.Z5 : aje.Y5, null, xfeVar);
        } else if (z3) {
            xfeVar.b(v0, true);
        } else {
            xfeVar.setBackgroundColorAnimatedReverse(v0);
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
                this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63.f).setListener(new sz0(this, (byte) 24)).start();
                this.h.setFocusableInTouchMode(false);
                this.I.j3.O(true);
                return;
            }
        }
        this.w.setVisibility(0);
        this.I.j3.O(z2);
        if (z2) {
            this.w.animate().setListener(null).cancel();
            this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(h63.f).start();
            this.I.post(new da2(this, (byte) 2));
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
                    ld9.a((dqb) arrayList.get(i3), linkedHashMap, this.M, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                    i2++;
                    if (i2 >= this.R) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
                this.h.append(spannableStringBuilder);
                this.h.K();
                v8a v8aVar = this.b.t0;
                if (v8aVar != null) {
                    v8aVar.f();
                }
                m0(false);
            }
        }
    }

    public final void r0(float f) {
        float a = trh.a(f, 0.0f, 1.0f);
        ie ieVar = this.c;
        if (ieVar != null && this.w != null) {
            ieVar.setTranslationY((1.0f - a) * ieVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        t0();
        v0();
    }

    public final void s0() {
        xfe xfeVar = this.r;
        boolean z = xfeVar.e.h;
        int i = this.R;
        LinkedHashMap linkedHashMap = this.L;
        ArrayList arrayList = this.M;
        if (z) {
            xfeVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            nn nnVar = (nn) linkedHashMap.remove(-1L);
            if (nnVar != null) {
                nnVar.setRemoved(new az1(this, nnVar, (byte) 22));
            }
            k0(nnVar);
            this.b.w(-1L, true);
            m0(false);
            this.h.setMaxLength(i);
            q0(this.c0, this.a, true);
        } else {
            xfeVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                ka2 ka2Var = new ka2(this);
                ka2Var.cacheType = cn.f();
                ka2Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, ka2Var);
                spannableString.setSpan(ka2Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.w(-1L, true);
                m0(true);
                k0(ka2Var);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            q0(this.c0, true, true);
        }
        this.h.k(true);
    }

    public final void t0() {
        if (this.w == null || this.s == null) {
            return;
        }
        fo0 fo0Var = this.U;
        int round = Math.round((1.0f - (fo0Var != null ? fo0Var.e : 0.0f)) * this.y);
        ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
        layoutParams.height = nm.M(74.0f) + round;
        this.w.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams2.bottomMargin = nm.M(13.0f) + round;
        this.s.setLayoutParams(layoutParams2);
    }

    public final void u0() {
        if (this.c != null) {
            this.H.setColor(aje.u0(aje.X5, this.resourceProvider));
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
        fo0 fo0Var = this.U;
        int Y1 = nm.Y1(fo0Var != null ? fo0Var.e : 0.0f, nm.M(72.0f), nm.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        t4f t4fVar = this.I;
        dx5 dx5Var = this.mSystemInsets;
        di0.i(t4fVar, dx5Var.b, dx5Var.d, a.getCurrentActionBarHeight(), Y1);
    }
}
