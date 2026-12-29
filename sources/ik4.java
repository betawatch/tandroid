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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ik4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public yj4 M;
    public zj4 N;
    public dk4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public an5 V;
    public boolean W;
    public ga4 X;
    public int Y;
    public int Z;
    public ov a;
    public int a0;
    public fk4 b;
    public jva c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final sj7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public ik4(sj7 sj7Var, ArrayList arrayList) {
        super(null);
        sj7 sj7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = sj7Var;
        if (sj7Var == null) {
            sj7 sj7Var3 = new sj7();
            this.r = sj7Var3;
            sj7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                sj7Var2 = this.r;
                if (obj == null) {
                    break;
                } else {
                    sj7Var2.a++;
                }
            }
            sj7Var2.b = "";
            sj7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(nm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = dc7.Q5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        cn.r(this.currentAccount, z);
        sj7 sj7Var4 = this.r;
        this.H = sj7Var4.g;
        this.I = sj7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(sj7 sj7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (sj7Var.g != i || z4) {
            sj7Var.e = -1;
            if (z5) {
                sj7Var.d = -1;
            }
        }
        sj7Var.g = i;
        sj7Var.b = str;
        sj7Var.c = arrayList;
        sj7Var.m = i2;
        sj7Var.i = arrayList3;
        sj7Var.h = arrayList2;
        sj7Var.n = z;
        byte b = 5;
        if (z2) {
            mk7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = ex7.c4;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((sj7) messagesController.L0.get(i4)).f);
                }
                sj7Var.f = i3 - 1;
                boolean d = ((sj7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, sj7Var);
                } else {
                    arrayList5.add(0, sj7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((sj7) messagesController.L0.get(i6)).f);
                }
                sj7Var.f = i5 + 1;
                messagesController.L0.add(sj7Var);
            }
            messagesController.O0.put(sj7Var.a, sj7Var);
            int i7 = sj7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.P4();
            }
            if (hashSet.contains(0)) {
                messagesController.m5(null);
            }
            if (messagesController.L0.size() == 1 && apa.m(messagesController.currentAccount) != 5) {
                apa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", apa.n1).apply();
            }
            messagesController.t3();
        } else {
            eVar.getMessagesController().K3(sj7Var);
        }
        cn7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new kz6(messagesStorage, sj7Var, z3, b));
        if (z3) {
            d7e d7eVar = new d7e();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = zt6.g(((sj7) V0.get(i8)).a, i8, 1, d7eVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(d7eVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, v41 v41Var) {
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            return;
        }
        if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
            new kb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
            mob.w(null, 2131750571, v41Var, null);
            return;
        }
        if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            mob.w(null, 2131750570, v41Var, null);
            return;
        }
        if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
            new kb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
            new kb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
            new kb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            return;
        }
        if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
            mob.w(null, 2131747745, v41Var, null);
            return;
        }
        if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
            new kb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        } else if (!"DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
            mob.w(null, 2131743294, v41Var, null);
        } else {
            new kb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
        }
    }

    public static void H0(final sj7 sj7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<g8c> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ze zeVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ze zeVar2 = new ze(3, null, eVar.getParentActivity());
            zeVar2.m0 = false;
            zeVar2.show();
            zeVar = zeVar2;
        }
        c7e c7eVar = new c7e();
        c7eVar.id = sj7Var.a;
        j0c j0cVar = new j0c();
        c7eVar.filter = j0cVar;
        int i5 = mk7.A5;
        j0cVar.contacts = (i & 1) != 0;
        j0cVar.non_contacts = (i & 2) != 0;
        j0cVar.groups = (i & 4) != 0;
        j0cVar.broadcasts = (i & 8) != 0;
        j0cVar.bots = (i & 16) != 0;
        j0cVar.exclude_muted = (i & 32) != 0;
        j0cVar.exclude_read = (i & 64) != 0;
        j0cVar.exclude_archived = (i & 128) != 0;
        j0cVar.id = sj7Var.a;
        j0cVar.title = new TLRPC.TL_textWithEntities();
        h0c h0cVar = c7eVar.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = h0cVar.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        h0cVar.title_noanimate = z;
        int i6 = h0cVar.flags;
        if (i2 < 0) {
            h0cVar.flags = i6 & (-134217729);
            h0cVar.color = 0;
        } else {
            h0cVar.flags = i6 | TLObject.FLAG_27;
            h0cVar.color = i2;
        }
        mk7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!gj3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new hj4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            h0c h0cVar2 = c7eVar.filter;
            if (i8 == 0) {
                arrayList4 = h0cVar2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = h0cVar2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = h0cVar2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ze zeVar3 = zeVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !gj3.B(longValue)) {
                    if (longValue > 0) {
                        k2d b2 = messagesController.b2(l);
                        if (b2 != null) {
                            q8c q8cVar = new q8c();
                            q8cVar.user_id = longValue;
                            q8cVar.access_hash = b2.access_hash;
                            arrayList4.add(q8cVar);
                        }
                    } else {
                        long j = -longValue;
                        bxb O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (qe2.T(O0)) {
                                i8c i8cVar = new i8c();
                                i8cVar.channel_id = j;
                                i8cVar.access_hash = O0.access_hash;
                                arrayList4.add(i8cVar);
                            } else {
                                m8c m8cVar = new m8c();
                                m8cVar.chat_id = j;
                                arrayList4.add(m8cVar);
                            }
                        }
                    }
                }
                i4++;
                zeVar = zeVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ze zeVar4 = zeVar;
        eVar.getConnectionsManager().sendRequest(c7eVar, new RequestDelegate() { // from class: ij4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ze zeVar5 = zeVar4;
                final sj7 sj7Var2 = sj7Var;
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
                nm.h3(new Runnable() { // from class: mj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (!z13) {
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                        } else {
                            ze zeVar6 = zeVar5;
                            if (zeVar6 != null) {
                                try {
                                    zeVar6.dismiss();
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                            }
                            ik4.D0(sj7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(sj7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            if (!mk7.g1().getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = h50.e(context, R.drawable.msg_other_new_outline);
                    e.setBounds(0, -nm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - nm.M(8.0f));
                    spannableString.setSpan(new rj4(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = h50.e(context, R.drawable.msg_other_new_filled);
                    Drawable e3 = h50.e(context, R.drawable.msg_other_new_filled_text);
                    int v0 = yle.v0(null, yle.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.Bi, false), mode));
                    wo2 wo2Var = new wo2(e2, e3);
                    wo2Var.setBounds(0, 0, wo2Var.getIntrinsicWidth(), wo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(wo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean r0(bxb bxbVar) {
        if (qe2.y(3, bxbVar)) {
            return true;
        }
        return qe2.t0(bxbVar) && !bxbVar.join_request;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            nn[] nnVarArr = (nn[]) spanned.getSpans(0, spanned.length(), nn.class);
            if (nnVarArr != null && nnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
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
        K0();
    }

    public final void B0(int i, boolean z) {
        sj7 sj7Var;
        if (this.W || (sj7Var = this.r) == null || !sj7Var.c() || !sj7Var.e()) {
            return;
        }
        this.W = true;
        this.X = new ga4((Object) this, z, i, (byte) 1);
        if (getLayoutContainer() != null) {
            this.X.run();
            this.X = null;
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                B0(size, false);
            }
        } else if (size > 0 && size > i) {
            B0(size, true);
        } else if (i > 0) {
            B0(i, false);
        }
    }

    public final void E0() {
        an5 an5Var = this.V;
        if (an5Var != null) {
            an5Var.f(true);
            this.V = null;
        }
        G0(new kj4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new nj4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, z ? this.J : this.K, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new k61(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(ak4 ak4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131750630, null);
            if (obj instanceof String) {
                zeVar.X = fj6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof k2d) {
                zeVar.X = fj6.a0(null, null, 2131750629, charSequence);
            } else {
                zeVar.X = fj6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            zeVar.V = fj6.M0(2131750635, null);
            if (obj instanceof String) {
                zeVar.X = fj6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof k2d) {
                zeVar.X = fj6.a0(null, null, 2131750634, charSequence);
            } else {
                zeVar.X = fj6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131744275, null), new ii((Object) this, (Object) ak4Var, z, (byte) 8));
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void K0() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M0 = fj6.M0(2131750656, null);
        String M02 = v0(this.x) ? fj6.M0(this.y ? 2131750658 : 2131750657, null) : null;
        final byte b = 0;
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: pj4
            public final /* synthetic */ ik4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ik4 ik4Var = this.b;
                switch (b2) {
                    case 0:
                        ik4Var.y0();
                        break;
                    case 1:
                        ik4Var.I0(true);
                        break;
                    case 2:
                        ik4Var.e = true;
                        ik4Var.K0();
                        break;
                    case 3:
                        ik4Var.I0(false);
                        break;
                    case 4:
                        ik4Var.f = true;
                        ik4Var.K0();
                        break;
                    default:
                        sj7 sj7Var = ik4Var.r;
                        if (sj7Var != null && sj7Var.c()) {
                            js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                            String M03 = fj6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M03;
                            zeVar.X = fj6.M0(2131750712, null);
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                            ik4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        ak4 ak4Var = new ak4(11, false);
        ak4Var.d = M0;
        ak4Var.e = M02;
        ak4Var.c = onClickListener;
        arrayList4.add(ak4Var);
        this.d = arrayList4.size();
        final byte b2 = 2;
        arrayList4.add(new ak4(2, false));
        arrayList4.add(ak4.d(null));
        String M03 = fj6.M0(2131750696, null);
        ak4 ak4Var2 = new ak4(0, false);
        ak4Var2.d = M03;
        arrayList4.add(ak4Var2);
        ak4 b3 = ak4.b(R.drawable.msg2_chats_add, fj6.M0(2131750736, null), false);
        final byte b4 = 1;
        b3.c = new View.OnClickListener(this) { // from class: pj4
            public final /* synthetic */ ik4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                ik4 ik4Var = this.b;
                switch (b22) {
                    case 0:
                        ik4Var.y0();
                        break;
                    case 1:
                        ik4Var.I0(true);
                        break;
                    case 2:
                        ik4Var.e = true;
                        ik4Var.K0();
                        break;
                    case 3:
                        ik4Var.I0(false);
                        break;
                    case 4:
                        ik4Var.f = true;
                        ik4Var.K0();
                        break;
                    default:
                        sj7 sj7Var = ik4Var.r;
                        if (sj7Var != null && sj7Var.c()) {
                            js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                            break;
                        } else {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                            String M032 = fj6.M0(2131750713, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M032;
                            zeVar.X = fj6.M0(2131750712, null);
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                            ik4Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                break;
                            }
                        }
                        break;
                }
            }
        };
        arrayList4.add(b3);
        int i2 = this.H;
        int i3 = mk7.A5;
        if ((i2 & 1) != 0) {
            arrayList4.add(ak4.c(1, fj6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(ak4.c(2, fj6.M0(2131750641, null), "non_contacts", true));
        }
        final byte b5 = 4;
        if ((this.H & 4) != 0) {
            arrayList4.add(ak4.c(4, fj6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(ak4.c(8, fj6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(ak4.c(16, fj6.M0(2131750724, null), "bots", true));
        }
        int i4 = 5;
        if (this.J.isEmpty()) {
            i = 5;
        } else {
            int size = (this.e || this.J.size() < 8) ? this.J.size() : Math.min(5, this.J.size());
            int i5 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i5 >= size) {
                    break;
                }
                int i6 = i4;
                long longValue = ((Long) arrayList2.get(i5)).longValue();
                ak4 ak4Var3 = new ak4(1, false);
                ak4Var3.g = true;
                ak4Var3.h = longValue;
                arrayList4.add(ak4Var3);
                i5++;
                i4 = i6;
            }
            i = i4;
            if (size != arrayList2.size()) {
                ak4 b6 = ak4.b(R.drawable.arrow_more, fj6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b6.c = new View.OnClickListener(this) { // from class: pj4
                    public final /* synthetic */ ik4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        ik4 ik4Var = this.b;
                        switch (b22) {
                            case 0:
                                ik4Var.y0();
                                break;
                            case 1:
                                ik4Var.I0(true);
                                break;
                            case 2:
                                ik4Var.e = true;
                                ik4Var.K0();
                                break;
                            case 3:
                                ik4Var.I0(false);
                                break;
                            case 4:
                                ik4Var.f = true;
                                ik4Var.K0();
                                break;
                            default:
                                sj7 sj7Var = ik4Var.r;
                                if (sj7Var != null && sj7Var.c()) {
                                    js4.X0(ik4Var, sj7Var.a, new jj4(ik4Var, (byte) 0));
                                    break;
                                } else {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                    String M032 = fj6.M0(2131750713, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M032;
                                    zeVar.X = fj6.M0(2131750712, null);
                                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                    ik4Var.showDialog(zeVar);
                                    TextView textView = (TextView) zeVar.d(-1);
                                    if (textView != null) {
                                        ane.X(textView, yle.k7, null);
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
        arrayList4.add(ak4.d(fj6.M0(2131750695, null)));
        sj7 sj7Var = this.r;
        if (!sj7Var.c()) {
            String M04 = fj6.M0(2131750701, null);
            ak4 ak4Var4 = new ak4(0, false);
            ak4Var4.d = M04;
            arrayList4.add(ak4Var4);
            ak4 b7 = ak4.b(R.drawable.msg2_chats_add, fj6.M0(2131750638, null), false);
            final byte b8 = 3;
            b7.c = new View.OnClickListener(this) { // from class: pj4
                public final /* synthetic */ ik4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b8;
                    ik4 ik4Var = this.b;
                    switch (b22) {
                        case 0:
                            ik4Var.y0();
                            break;
                        case 1:
                            ik4Var.I0(true);
                            break;
                        case 2:
                            ik4Var.e = true;
                            ik4Var.K0();
                            break;
                        case 3:
                            ik4Var.I0(false);
                            break;
                        case 4:
                            ik4Var.f = true;
                            ik4Var.K0();
                            break;
                        default:
                            sj7 sj7Var2 = ik4Var.r;
                            if (sj7Var2 != null && sj7Var2.c()) {
                                js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                String M032 = fj6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = fj6.M0(2131750712, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                ik4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b7);
            int i7 = this.H;
            int i8 = mk7.A5;
            if ((i7 & 32) != 0) {
                arrayList4.add(ak4.c(32, fj6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(ak4.c(64, fj6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(ak4.c(128, fj6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                int size2 = (this.f || this.K.size() < 8) ? this.K.size() : Math.min(i, this.K.size());
                int i9 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i9 >= size2) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i9)).longValue();
                    ak4 ak4Var5 = new ak4(1, false);
                    ak4Var5.g = false;
                    ak4Var5.h = longValue2;
                    arrayList4.add(ak4Var5);
                    i9++;
                }
                if (size2 != arrayList.size()) {
                    ak4 b9 = ak4.b(R.drawable.arrow_more, fj6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b9.c = new View.OnClickListener(this) { // from class: pj4
                        public final /* synthetic */ ik4 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b5;
                            ik4 ik4Var = this.b;
                            switch (b22) {
                                case 0:
                                    ik4Var.y0();
                                    break;
                                case 1:
                                    ik4Var.I0(true);
                                    break;
                                case 2:
                                    ik4Var.e = true;
                                    ik4Var.K0();
                                    break;
                                case 3:
                                    ik4Var.I0(false);
                                    break;
                                case 4:
                                    ik4Var.f = true;
                                    ik4Var.K0();
                                    break;
                                default:
                                    sj7 sj7Var2 = ik4Var.r;
                                    if (sj7Var2 != null && sj7Var2.c()) {
                                        js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                        break;
                                    } else {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                        String M032 = fj6.M0(2131750713, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M032;
                                        zeVar.X = fj6.M0(2131750712, null);
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                        ik4Var.showDialog(zeVar);
                                        TextView textView = (TextView) zeVar.d(-1);
                                        if (textView != null) {
                                            ane.X(textView, yle.k7, null);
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
            arrayList4.add(ak4.d(fj6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new ak4(9, false));
            arrayList4.add(new ak4(10, false));
            arrayList4.add(ak4.d(fj6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = fj6.M0(2131750626, null);
            ak4 ak4Var6 = new ak4(0, false);
            ak4Var6.d = M05;
            ak4Var6.f = true;
            arrayList4.add(ak4Var6);
            arrayList4.add(ak4.b(R.drawable.msg2_link2, fj6.M0(2131750625, null), false));
            arrayList4.add(ak4.d(fj6.M0(2131750666, null)));
        } else {
            String M06 = fj6.M0(2131750668, null);
            ak4 ak4Var7 = new ak4(0, false);
            ak4Var7.d = M06;
            ak4Var7.f = true;
            arrayList4.add(ak4Var7);
            arrayList4.add(new ak4(8, false));
            for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i10);
                ak4 ak4Var8 = new ak4(7, false);
                ak4Var8.m = tL_exportedChatlistInvite;
                arrayList4.add(ak4Var8);
            }
            arrayList4.add(ak4.d(sj7Var.c() ? fj6.M0(2131750666, null) : fj6.M0(2131750667, null)));
        }
        if (!this.s) {
            ak4 b10 = ak4.b(0, fj6.M0(2131750713, null), true);
            final byte b11 = 5;
            b10.c = new View.OnClickListener(this) { // from class: pj4
                public final /* synthetic */ ik4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b11;
                    ik4 ik4Var = this.b;
                    switch (b22) {
                        case 0:
                            ik4Var.y0();
                            break;
                        case 1:
                            ik4Var.I0(true);
                            break;
                        case 2:
                            ik4Var.e = true;
                            ik4Var.K0();
                            break;
                        case 3:
                            ik4Var.I0(false);
                            break;
                        case 4:
                            ik4Var.f = true;
                            ik4Var.K0();
                            break;
                        default:
                            sj7 sj7Var2 = ik4Var.r;
                            if (sj7Var2 != null && sj7Var2.c()) {
                                js4.X0(ik4Var, sj7Var2.a, new jj4(ik4Var, (byte) 0));
                                break;
                            } else {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ik4Var.getParentActivity());
                                String M032 = fj6.M0(2131750713, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M032;
                                zeVar.X = fj6.M0(2131750712, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751521, null), new gj4(ik4Var, (byte) 2));
                                ik4Var.showDialog(zeVar);
                                TextView textView = (TextView) zeVar.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            arrayList4.add(b10);
            arrayList4.add(ak4.d(null));
        }
        fk4 fk4Var = this.b;
        if (fk4Var != null) {
            fk4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.a != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.Rl, false);
                if (v0 == this.Z && v02 == this.a0) {
                    return;
                }
                this.Z = v0;
                this.a0 = v02;
                int i = 0;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.a.getChildCount();
                    } else {
                        ov ovVar = this.a;
                        hiddenChildCount = i == 1 ? ovVar.getHiddenChildCount() : i == 2 ? ovVar.getCachedChildCount() : ovVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.a.getChildAt(i2);
                        } else {
                            ov ovVar2 = this.a;
                            Z = i == 1 ? ovVar2.Z(i2) : i == 2 ? ovVar2.S(i2) : ovVar2.R(i2);
                        }
                        if (Z instanceof q9f) {
                            q9f q9fVar = (q9f) Z;
                            q9fVar.e0 = true;
                            q9fVar.U = v0;
                            q9fVar.V = v02;
                            if (i != 0) {
                                ((q9f) Z).i(0);
                            }
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.s;
        gva gvaVar = this.simpleActionBar;
        sj7 sj7Var = this.r;
        byte b2 = 0;
        if (z) {
            gvaVar.setTitle(fj6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = gvaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(dc7.Q5(oz3.m(sj7Var.b, titleFontMetricsInt, false, null, 0), sj7Var.c, titleFontMetricsInt, false));
            gva gvaVar2 = this.simpleActionBar;
            if (gvaVar2 != null) {
                if (gvaVar2.getTitleTextView() != null) {
                    this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
                }
            }
        }
        byte b3 = 17;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, b3));
        this.c = this.simpleActionBar.D(1, fj6.M0(this.s ? 2131751676 : 2131745475, null), null, null);
        qa1 qa1Var = new qa1((byte) 2, context, this);
        this.fragmentView = qa1Var;
        ov ovVar = new ov(b3, context, this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        qa1Var.addView(this.a, euh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        fk4 fk4Var = new fk4(this, context);
        this.b = fk4Var;
        ovVar2.setAdapter(fk4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new gj4(this, b));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.a.setItemAnimator(re3Var);
        this.a.setOnScrollListener(new fq2(this, (byte) 12));
        t0(false);
        if (!this.R && sj7Var != null && sj7Var.c()) {
            this.R = true;
            fvd fvdVar = new fvd();
            m5c m5cVar = new m5c();
            fvdVar.chatlist = m5cVar;
            m5cVar.filter_id = sj7Var.a;
            this.Q = getConnectionsManager().sendRequest(fvdVar, new lj4(this, b2));
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 4);
        arrayList.add(new cne(this.a, 16, new Class[]{bm5.class, pie.class, q9f.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.j7));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.k6));
        arrayList.add(new cne(this.a, 262144, new Class[]{pie.class}, new String[]{"ImageView"}, (Drawable[]) null, (bne) null, yle.H6));
        arrayList.add(new cne(this.a, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        bx3 bx3Var;
        dk4 dk4Var = this.O;
        if (dk4Var == null || (bx3Var = dk4Var.b) == null || !bx3Var.e) {
            return s0(z);
        }
        if (!z) {
            return false;
        }
        bx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        dk4 dk4Var;
        View view = this.fragmentView;
        if (view == null || (dk4Var = this.O) == null || !dk4Var.b.e) {
            return;
        }
        view.requestLayout();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        K0();
        ga4 ga4Var = this.X;
        if (ga4Var != null) {
            ga4Var.run();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        bx3 bx3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                dk4 dk4Var = this.O;
                if (dk4Var != null && (bx3Var = dk4Var.b) != null && bx3Var.getEditText() != null && (themedColor = getThemedColor(yle.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (!this.c.x.f) {
            return true;
        }
        byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z2 = this.s;
            ze zeVar = alertDialog$Builder.a;
            if (z2) {
                zeVar.V = fj6.M0(2131750706, null);
                zeVar.X = fj6.M0(2131750708, null);
                alertDialog$Builder.j(fj6.M0(2131750707, null), new gj4(this, b));
            } else {
                zeVar.V = fj6.M0(2131750705, null);
                zeVar.X = fj6.M0(2131750709, null);
                alertDialog$Builder.j(fj6.M0(2131754169, null), new gj4(this, (byte) 3));
            }
            alertDialog$Builder.g(fj6.M0(2131747112, null), new gj4(this, (byte) 4));
            showDialog(zeVar);
        }
        return false;
    }

    public final void t0(boolean z) {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.x) && this.x.length() <= 12;
        if (z3) {
            z3 = ((this.H & mk7.B5) == 0 && this.J.isEmpty()) ? false : true;
            if (z3 && !this.s) {
                this.h = false;
                sj7 sj7Var = this.r;
                if (sj7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (sj7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (sj7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(sj7Var.h);
                    Collections.sort(this.J);
                    if (!sj7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(sj7Var.i);
                    Collections.sort(this.K);
                    if (!sj7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (sj7Var.n == (!this.y) && TextUtils.equals(sj7Var.b, this.x) && sj7Var.g == this.H) {
                    z2 = this.h;
                }
                z3 = z2;
            }
        }
        this.c.a(z3, z);
    }

    public final void u0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = mk7.B5;
                int i3 = i & i2;
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = fj6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = fj6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = fj6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = fj6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = fj6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = fj6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = fj6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                String str = M0.length() <= 12 ? M0 : "";
                this.x = str;
                yj4 yj4Var = this.M;
                if (yj4Var != null) {
                    yj4Var.e(nn.cloneSpans(str, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                ci9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        mk7 messagesController = getMessagesController();
        sj7 sj7Var = this.r;
        messagesController.D5(sj7Var);
        ArrayList<g8c> arrayList = new ArrayList<>();
        for (int i = 0; i < sj7Var.h.size(); i++) {
            long longValue = ((Long) sj7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (arrayList.size() > (getUserConfig().p() ? getMessagesController().r4.u1 : getMessagesController().r4.t1).f()) {
            showDialog(new kb6(4, this.currentAccount, null, getParentActivity(), this));
            return;
        }
        if (arrayList.isEmpty()) {
            fj4 fj4Var = new fj4(sj7Var, null);
            fj4Var.y = new jj4(this, (byte) 3);
            fj4Var.x = new jj4(this, (byte) 4);
            presentFragment(fj4Var);
            return;
        }
        dvd dvdVar = new dvd();
        m5c m5cVar = new m5c();
        dvdVar.chatlist = m5cVar;
        m5cVar.filter_id = sj7Var.a;
        dvdVar.peers = arrayList;
        dvdVar.title = "";
        getConnectionsManager().sendRequest(dvdVar, new lj4(this, (byte) 1));
    }

    public final void x0() {
        if (!this.w) {
            finishFragment();
            return;
        }
        this.w = false;
        Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
        sj7 sj7Var = this.r;
        Spannable Q5 = dc7.Q5(oz3.m(sj7Var.b, titleFontMetricsInt, false, null, 0), sj7Var.c, titleFontMetricsInt, false);
        gva gvaVar = this.simpleActionBar;
        gvaVar.getClass();
        i63 i63Var = i63.h;
        if (gvaVar.O()) {
            gvaVar.c.f(Q5, true, 220L, i63Var);
        } else {
            gvaVar.setTitle(Q5);
        }
    }

    public final void y0() {
        this.y = !this.y;
        zj4 zj4Var = this.N;
        if (zj4Var != null) {
            ck ckVar = zj4Var.r;
            String str = null;
            if (v0(this.x)) {
                str = fj6.M0(this.y ? 2131750658 : 2131750657, null);
            }
            ckVar.setText(str);
        }
        cn.r(this.currentAccount, this.y);
        t0(true);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            if (gvaVar.getTitleTextView() != null) {
                this.simpleActionBar.getTitleTextView().setEmojiCacheType(this.y ? 0 : 26);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                this.simpleActionBar.getTitleTextView2().setEmojiCacheType(this.y ? 0 : 26);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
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
                    sj7 sj7Var = this.r;
                    int i2 = sj7Var.g;
                    int i3 = mk7.A5;
                    sj7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
