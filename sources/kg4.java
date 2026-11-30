// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kg4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public zf4 J;
    public ag4 K;
    public fg4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public jh5 S;
    public boolean T;
    public c74 U;
    public int V;
    public int W;
    public int X;
    public fu a;
    public hg4 b;
    public yna c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final id7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public kg4(id7 id7Var, ArrayList arrayList) {
        super(null);
        id7 id7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = id7Var;
        if (id7Var == null) {
            id7 id7Var3 = new id7();
            this.r = id7Var3;
            id7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                id7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    id7Var2.a++;
                }
            }
            id7Var2.b = "";
            id7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(gl.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = yv3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = y57.A5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        vl.r(this.currentAccount, z);
        id7 id7Var4 = this.r;
        this.E = id7Var4.g;
        this.F = id7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence D0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!ce7.e1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = b00.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -gl.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - gl.M(8.0f));
                    spannableString.setSpan(new sf4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = b00.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = b00.e(context, R.drawable.msg_other_new_filled_text);
                    int w0 = pqb.w0(null, pqb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.Ji, false), mode));
                    in2 in2Var = new in2(e2, e3);
                    in2Var.setBounds(0, 0, in2Var.getIntrinsicWidth(), in2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(in2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean h0(TLRPC.Chat chat) {
        if (fd2.y(3, chat)) {
            return true;
        }
        return fd2.t0(chat) && !chat.join_request;
    }

    public static boolean l0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            gm[] gmVarArr = (gm[]) spanned.getSpans(0, spanned.length(), gm.class);
            if (gmVarArr != null && gmVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void t0(id7 id7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (id7Var.g != i || z4) {
            id7Var.e = -1;
            if (z5) {
                id7Var.d = -1;
            }
        }
        id7Var.g = i;
        id7Var.b = str;
        id7Var.c = arrayList;
        id7Var.m = i2;
        id7Var.i = arrayList3;
        id7Var.h = arrayList2;
        id7Var.n = z;
        byte b = 5;
        if (z2) {
            ce7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = ep7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((id7) messagesController.G0.get(i4)).f);
                }
                id7Var.f = i3 - 1;
                boolean d = ((id7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, id7Var);
                } else {
                    arrayList5.add(0, id7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((id7) messagesController.G0.get(i6)).f);
                }
                id7Var.f = i5 + 1;
                messagesController.G0.add(id7Var);
            }
            messagesController.J0.put(id7Var.a, id7Var);
            int i7 = id7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.K4();
            }
            if (hashSet.contains(0)) {
                messagesController.h5(null);
            }
            if (messagesController.G0.size() == 1 && kha.m(messagesController.currentAccount) != 5) {
                kha.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", kha.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().F3(id7Var);
        }
        rg7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new zs6(messagesStorage, id7Var, z3, b));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = me4.g(((id7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void w0(TLRPC.TL_error tL_error, e eVar, e31 e31Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new o56(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            mqb.x(null, 2131750605, e31Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            mqb.x(null, 2131750604, e31Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new o56(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new o56(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new o56(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            mqb.x(null, 2131747932, e31Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new o56(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            mqb.x(null, 2131743526, e31Var, null);
        } else {
            new o56(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void y0(final id7 id7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        hd hdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            hd hdVar2 = new hd(3, null, eVar.getParentActivity());
            hdVar2.j0 = false;
            hdVar2.show();
            hdVar = hdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = id7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = ce7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = id7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | TLObject.FLAG_27;
            tL_dialogFilter2.color = i2;
        }
        ce7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!fg3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new if4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                hd hdVar3 = hdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !fg3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (fd2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                hdVar = hdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final hd hdVar4 = hdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() { // from class: jf4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final hd hdVar5 = hdVar4;
                final id7 id7Var2 = id7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                gl.d3(new Runnable() { // from class: nf4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            hd hdVar6 = hdVar5;
                            if (hdVar6 != null) {
                                try {
                                    hdVar6.dismiss();
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                }
                            }
                            kg4.t0(id7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        t0(id7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(bg4 bg4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = sc6.M0(2131750664, null);
            if (obj instanceof String) {
                hdVar.U = sc6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = sc6.a0(null, null, 2131750663, charSequence);
            } else {
                hdVar.U = sc6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            hdVar.S = sc6.M0(2131750669, null);
            if (obj instanceof String) {
                hdVar.U = sc6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = sc6.a0(null, null, 2131750668, charSequence);
            } else {
                hdVar.U = sc6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131744504, null), new ah((Object) this, (Object) bg4Var, z, (byte) 8));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    public final void B0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = sc6.M0(2131750690, null);
        String M02 = l0(this.x) ? sc6.M0(this.y ? 2131750692 : 2131750691, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: qf4
            public final /* synthetic */ kg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                kg4 kg4Var = this.b;
                switch (b2) {
                    case 0:
                        kg4Var.o0();
                        break;
                    case 1:
                        kg4Var.z0(true);
                        break;
                    case 2:
                        kg4Var.e = true;
                        kg4Var.B0();
                        break;
                    case 3:
                        kg4Var.z0(false);
                        break;
                    case 4:
                        kg4Var.f = true;
                        kg4Var.B0();
                        break;
                    default:
                        id7 id7Var = kg4Var.r;
                        if (id7Var != null && id7Var.c()) {
                            no4.c1(kg4Var, id7Var.a, new kf4(kg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                            String M03 = sc6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M03;
                            hdVar.U = sc6.M0(2131750746, null);
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                            kg4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        bg4 bg4Var = new bg4(11, false);
        bg4Var.d = M0;
        bg4Var.e = M02;
        bg4Var.c = onClickListener;
        arrayList4.add(bg4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new bg4(2, false));
        arrayList4.add(bg4.d(null));
        String M03 = sc6.M0(2131750730, null);
        bg4 bg4Var2 = new bg4(0, false);
        bg4Var2.d = M03;
        arrayList4.add(bg4Var2);
        bg4 b3 = bg4.b(R.drawable.msg2_chats_add, sc6.M0(2131750770, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: qf4
            public final /* synthetic */ kg4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                kg4 kg4Var = this.b;
                switch (b22) {
                    case 0:
                        kg4Var.o0();
                        break;
                    case 1:
                        kg4Var.z0(true);
                        break;
                    case 2:
                        kg4Var.e = true;
                        kg4Var.B0();
                        break;
                    case 3:
                        kg4Var.z0(false);
                        break;
                    case 4:
                        kg4Var.f = true;
                        kg4Var.B0();
                        break;
                    default:
                        id7 id7Var = kg4Var.r;
                        if (id7Var != null && id7Var.c()) {
                            no4.c1(kg4Var, id7Var.a, new kf4(kg4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                            String M032 = sc6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M032;
                            hdVar.U = sc6.M0(2131750746, null);
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                            kg4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.E;
        int i3 = ce7.s5;
        if ((i2 & 1) != 0) {
            arrayList4.add(bg4.c(1, sc6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(bg4.c(2, sc6.M0(2131750675, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.E & 4) != 0) {
            arrayList4.add(bg4.c(4, sc6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(bg4.c(8, sc6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(bg4.c(16, sc6.M0(2131750758, null), "bots", true));
        }
        int i4 = 5;
        if (this.G.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.G.size() < 8) ? this.G.size() : Math.min(5, this.G.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.G;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                bg4 bg4Var3 = new bg4(1, false);
                bg4Var3.g = true;
                bg4Var3.h = longValue;
                arrayList4.add(bg4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                bg4 b6 = bg4.b(R.drawable.arrow_more, sc6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: qf4
                    public final /* synthetic */ kg4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        kg4 kg4Var = this.b;
                        switch (b22) {
                            case 0:
                                kg4Var.o0();
                                break;
                            case 1:
                                kg4Var.z0(true);
                                break;
                            case 2:
                                kg4Var.e = true;
                                kg4Var.B0();
                                break;
                            case 3:
                                kg4Var.z0(false);
                                break;
                            case 4:
                                kg4Var.f = true;
                                kg4Var.B0();
                                break;
                            default:
                                id7 id7Var = kg4Var.r;
                                if (id7Var != null && id7Var.c()) {
                                    no4.c1(kg4Var, id7Var.a, new kf4(kg4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                                    String M032 = sc6.M0(2131750747, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M032;
                                    hdVar.U = sc6.M0(2131750746, null);
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                                    kg4Var.showDialog(hdVar);
                                    TextView textView = (TextView) hdVar.c(-1);
                                    if (textView != null) {
                                        nrb.X(textView, pqb.q7, null);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                };
                arrayList4.add(b6);
            }
        }
        arrayList4.add(bg4.d(sc6.M0(2131750729, null)));
        id7 id7Var = this.r;
        if (!id7Var.c()) {
            String M04 = sc6.M0(2131750735, null);
            bg4 bg4Var4 = new bg4(0, false);
            bg4Var4.d = M04;
            arrayList4.add(bg4Var4);
            bg4 b7 = bg4.b(R.drawable.msg2_chats_add, sc6.M0(2131750672, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: qf4
                public final /* synthetic */ kg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    kg4 kg4Var = this.b;
                    switch (b22) {
                        case 0:
                            kg4Var.o0();
                            break;
                        case 1:
                            kg4Var.z0(true);
                            break;
                        case 2:
                            kg4Var.e = true;
                            kg4Var.B0();
                            break;
                        case 3:
                            kg4Var.z0(false);
                            break;
                        case 4:
                            kg4Var.f = true;
                            kg4Var.B0();
                            break;
                        default:
                            id7 id7Var2 = kg4Var.r;
                            if (id7Var2 != null && id7Var2.c()) {
                                no4.c1(kg4Var, id7Var2.a, new kf4(kg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                                String M032 = sc6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M032;
                                hdVar.U = sc6.M0(2131750746, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                                kg4Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.E;
            int i8 = ce7.s5;
            if ((i7 & 32) != 0) {
                arrayList4.add(bg4.c(32, sc6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(bg4.c(64, sc6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(bg4.c(128, sc6.M0(2131750761, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                int size2 = (this.f || this.H.size() < 8) ? this.H.size() : Math.min(i, this.H.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.H;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    bg4 bg4Var5 = new bg4(1, false);
                    bg4Var5.g = false;
                    bg4Var5.h = longValue2;
                    arrayList4.add(bg4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    bg4 b9 = bg4.b(R.drawable.arrow_more, sc6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: qf4
                        public final /* synthetic */ kg4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            kg4 kg4Var = this.b;
                            switch (b22) {
                                case 0:
                                    kg4Var.o0();
                                    break;
                                case 1:
                                    kg4Var.z0(true);
                                    break;
                                case 2:
                                    kg4Var.e = true;
                                    kg4Var.B0();
                                    break;
                                case 3:
                                    kg4Var.z0(false);
                                    break;
                                case 4:
                                    kg4Var.f = true;
                                    kg4Var.B0();
                                    break;
                                default:
                                    id7 id7Var2 = kg4Var.r;
                                    if (id7Var2 != null && id7Var2.c()) {
                                        no4.c1(kg4Var, id7Var2.a, new kf4(kg4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                                        String M032 = sc6.M0(2131750747, null);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.S = M032;
                                        hdVar.U = sc6.M0(2131750746, null);
                                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                        alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                                        kg4Var.showDialog(hdVar);
                                        TextView textView = (TextView) hdVar.c(-1);
                                        if (textView != null) {
                                            nrb.X(textView, pqb.q7, null);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    };
                    arrayList4.add(b9);
                }
            }
            arrayList4.add(bg4.d(sc6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new bg4(9, false));
            arrayList4.add(new bg4(10, false));
            arrayList4.add(bg4.d(sc6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = sc6.M0(2131750660, null);
            bg4 bg4Var6 = new bg4(0, false);
            bg4Var6.d = M05;
            bg4Var6.f = true;
            arrayList4.add(bg4Var6);
            arrayList4.add(bg4.b(R.drawable.msg2_link2, sc6.M0(2131750659, null), false));
            arrayList4.add(bg4.d(sc6.M0(2131750700, null)));
        } else {
            String M06 = sc6.M0(2131750702, null);
            bg4 bg4Var7 = new bg4(0, false);
            bg4Var7.d = M06;
            bg4Var7.f = true;
            arrayList4.add(bg4Var7);
            arrayList4.add(new bg4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                bg4 bg4Var8 = new bg4(7, false);
                bg4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(bg4Var8);
            }
            arrayList4.add(bg4.d(id7Var.c() ? sc6.M0(2131750700, null) : sc6.M0(2131750701, null)));
        }
        if (!this.s) {
            bg4 b10 = bg4.b(0, sc6.M0(2131750747, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: qf4
                public final /* synthetic */ kg4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    kg4 kg4Var = this.b;
                    switch (b22) {
                        case 0:
                            kg4Var.o0();
                            break;
                        case 1:
                            kg4Var.z0(true);
                            break;
                        case 2:
                            kg4Var.e = true;
                            kg4Var.B0();
                            break;
                        case 3:
                            kg4Var.z0(false);
                            break;
                        case 4:
                            kg4Var.f = true;
                            kg4Var.B0();
                            break;
                        default:
                            id7 id7Var2 = kg4Var.r;
                            if (id7Var2 != null && id7Var2.c()) {
                                no4.c1(kg4Var, id7Var2.a, new kf4(kg4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg4Var.getParentActivity());
                                String M032 = sc6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M032;
                                hdVar.U = sc6.M0(2131750746, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new hf4(kg4Var, (byte) 2));
                                kg4Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(bg4.d(null));
        }
        hg4 hg4Var = this.b;
        if (hg4Var != null) {
            hg4Var.E(arrayList3, arrayList4);
        }
    }

    public final void C0() {
        int hiddenChildCount;
        View X;
        try {
            if (this.a != null) {
                int w0 = pqb.w0(null, pqb.y6, false);
                int w02 = pqb.w0(null, pqb.Zl, false);
                if (w0 == this.W && w02 == this.X) {
                    return;
                }
                this.W = w0;
                this.X = w02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        fu fuVar = this.a;
                        hiddenChildCount = i == 1 ? fuVar.getHiddenChildCount() : i == 2 ? fuVar.getCachedChildCount() : fuVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            X = this.a.getChildAt(i2);
                        } else {
                            fu fuVar2 = this.a;
                            X = i == 1 ? fuVar2.X(i2) : i == 2 ? fuVar2.Q(i2) : fuVar2.P(i2);
                        }
                        if (X instanceof mdc) {
                            mdc mdcVar = (mdc) X;
                            mdcVar.b0 = true;
                            mdcVar.R = w0;
                            mdcVar.S = w02;
                            if (i != 0) {
                                ((mdc) X).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.li));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return i0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        vna vnaVar = this.simpleActionBar;
        id7 id7Var = this.r;
        byte b2 = 0;
        if (z) {
            vnaVar.setTitle(sc6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = vnaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(y57.A5(yv3.m(id7Var.b, titleFontMetricsInt, false, null, 0), id7Var.c, titleFontMetricsInt, false));
            vna vnaVar2 = this.simpleActionBar;
            if (vnaVar2 != null) {
                if (vnaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, b3));
        this.c = this.simpleActionBar.u(sc6.M0(this.s ? 2131751710 : 2131745666, null));
        y81 y81Var = new y81((byte) 2, context, this);
        this.fragmentView = y81Var;
        fu fuVar = new fu(b3, context, this);
        this.a = fuVar;
        fuVar.u1();
        this.a.setLayoutManager(new a66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        y81Var.addView(this.a, que.c(-1.0f, -1));
        fu fuVar2 = this.a;
        hg4 hg4Var = new hg4(this, context);
        this.b = hg4Var;
        fuVar2.setAdapter(hg4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new hf4(this, b));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.a.setItemAnimator(ic3Var);
        this.a.setOnScrollListener(new cp2(this, (byte) 10));
        j0(false);
        if (!this.O && id7Var != null && id7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = id7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new mf4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 4);
        arrayList.add(new prb(this.a, 16, new Class[]{kg5.class, hnb.class, mdc.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.q6));
        arrayList.add(new prb(this.a, 262144, new Class[]{hnb.class}, new String[]{"ImageView"}, (Drawable[]) null, (orb) null, pqb.N6));
        arrayList.add(new prb(this.a, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        return arrayList;
    }

    public final boolean i0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            hd hdVar = alertDialog$Builder.a;
            if (z2) {
                hdVar.S = sc6.M0(2131750740, null);
                hdVar.U = sc6.M0(2131750742, null);
                alertDialog$Builder.j(sc6.M0(2131750741, null), new hf4(this, b));
            } else {
                hdVar.S = sc6.M0(2131750739, null);
                hdVar.U = sc6.M0(2131750743, null);
                alertDialog$Builder.j(sc6.M0(2131754201, null), new hf4(this, (byte) 3));
            }
            alertDialog$Builder.g(sc6.M0(2131747299, null), new hf4(this, (byte) 4));
            showDialog(hdVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.E & ce7.t5) == 0 && this.G.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                id7 id7Var = this.r;
                if (id7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (id7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (id7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(id7Var.h);
                    Collections.sort(this.G);
                    if (!id7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(id7Var.i);
                    Collections.sort(this.H);
                    if (!id7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (id7Var.n == (!this.y) && TextUtils.equals(id7Var.b, this.x) && id7Var.g == this.E) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void k0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = ce7.t5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = sc6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = sc6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = sc6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = sc6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = sc6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = sc6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = sc6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                zf4 zf4Var = this.J;
                if (zf4Var != null) {
                    zf4Var.e(gm.cloneSpans(str, -1, zf4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                na9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void m0() {
        ce7 messagesController = getMessagesController();
        id7 id7Var = this.r;
        messagesController.y5(id7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < id7Var.h.size(); i++) {
            long longValue = ((Long) id7Var.h.get(i)).longValue();
            if (longValue < 0 && h0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().l4.k1 : getMessagesController().l4.j1).f()) {
            showDialog(new o56(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            gf4 gf4Var = new gf4(id7Var, null);
            gf4Var.y = new kf4(this, (byte) 3);
            gf4Var.x = new kf4(this, (byte) 4);
            presentFragment(gf4Var);
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = id7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new mf4(this, (byte) 1));
    }

    public final void n0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        id7 id7Var = this.r;
        Spannable A5 = y57.A5(yv3.m(id7Var.b, titleFontMetricsInt, false, null, 0), id7Var.c, titleFontMetricsInt, false);
        vna vnaVar = this.simpleActionBar;
        vnaVar.getClass();
        vnaVar.K(A5, true, 220L, t43.h);
    }

    public final void o0() {
        this.y = !this.y;
        ag4 ag4Var = this.K;
        if (ag4Var != null) {
            ri riVar = ag4Var.r;
            String str = null;
            if (l0(this.x)) {
                str = sc6.M0(this.y ? 2131750692 : 2131750691, null);
            }
            riVar.setText(str);
        }
        vl.r(this.currentAccount, this.y);
        j0(true);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            if (vnaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vt3 vt3Var;
        fg4 fg4Var = this.L;
        if (fg4Var == null || (vt3Var = fg4Var.b) == null || !vt3Var.e) {
            return i0(z);
        }
        if (!z) {
            return false;
        }
        vt3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        B0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        fg4 fg4Var;
        View view = this.fragmentView;
        if (view == null || (fg4Var = this.L) == null || !fg4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        B0();
        c74 c74Var = this.U;
        if (c74Var != null) {
            c74Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        vt3 vt3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            C0();
            try {
                fg4 fg4Var = this.L;
                if (fg4Var != null && (vt3Var = fg4Var.b) != null && vt3Var.getEditText() != null && (themedColor = getThemedColor(pqb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    public final void p0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
                if (i >= arrayList.size()) {
                    i = -1;
                    break;
                } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    id7 id7Var = this.r;
                    int i2 = id7Var.g;
                    int i3 = ce7.s5;
                    id7Var.g = i2 & (-513);
                }
                B0();
            }
        }
    }

    public final void q0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        B0();
    }

    public final void r0(int i, boolean z) {
        id7 id7Var;
        if (this.T || (id7Var = this.r) == null || !id7Var.c() || !id7Var.e()) {
            return;
        }
        this.T = true;
        this.U = new c74((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.U.run();
            this.U = null;
        }
    }

    public final void s0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (!z) {
            if (size > 0) {
                r0(size, false);
            }
        } else if (size > 0 && size > i) {
            r0(size, true);
        } else if (i > 0) {
            r0(i, false);
        }
    }

    public final void u0() {
        jh5 jh5Var = this.S;
        if (jh5Var != null) {
            jh5Var.f(true);
            this.S = null;
        }
        x0(new lf4(this, (byte) 0), true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        y0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new ey3(this, runnable, (byte) 27));
    }

    public final void z0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, z ? this.G : this.H, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new u41((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }
}
