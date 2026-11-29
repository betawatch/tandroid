// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg implements fe, vk3, hp8, lub, ResultCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gg(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.a = (byte) 2;
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // vk3
    public final boolean E() {
        return false;
    }

    @Override // hp8
    public final void a(do4 do4Var) {
        boolean z;
        sl2 sl2Var = (sl2) this.d;
        long j = this.c;
        pl2 pl2Var = (pl2) this.e;
        int i = this.b;
        synchronized (tl2.d) {
            Spannable spannable = (Spannable) sl2Var.a.get();
            if (spannable == null || sl2Var.b.get(Long.valueOf(j)) != pl2Var) {
                return;
            }
            if (!(spannable instanceof nl2) || ((nl2) spannable).a) {
                z = false;
            } else {
                tl2.a(spannable, i, (g46) do4Var.b);
                z = true;
            }
            hm.c3(new jl2(sl2Var, j, pl2Var, i, z, do4Var));
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        cub cubVar = (cub) this.d;
        tf2 tf2Var = (tf2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = tf2Var.b;
        if (drawable instanceof lj7) {
            lj7 lj7Var = (lj7) drawable;
            lj7Var.r(this.b >= 0 ? 100 : -100, cub.f((Bitmap) pair.second));
            lj7Var.s(cubVar.M);
        }
        cubVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        bl3 bl3Var2 = (bl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((mh7) arrayList.get(0)).a;
        Activity parentActivity = bl3Var2.getParentActivity();
        final int i3 = this.b;
        final qu0 qu0Var = new qu0(u2cVar, bl3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        ye7 t1 = ye7.t1(i3);
        final long j2 = this.c;
        t1.Y1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User Y1 = ye7.t1(i3).Y1(Long.valueOf(j));
            str = nec.l(Y1);
            z3 = true;
            if (Y1.bot_verification_icon == botVerifierSettings.icon) {
                vu0.a(parentActivity, i3, j2, j, botVerifierSettings, qu0Var);
                return true;
            }
            activity = parentActivity;
            user = Y1;
            chat = null;
            chat2 = Y1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-j));
            str = N0 == null ? "" : N0.title;
            if (N0.bot_verification_icon == botVerifierSettings.icon) {
                vu0.a(activity, i3, j2, j, botVerifierSettings, qu0Var);
                return true;
            }
            i3 = i3;
            chat = N0;
            user = null;
            chat2 = N0;
        }
        boolean z4 = z3;
        final my0 i4 = um8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = ht2.m(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        m.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int L = hm.L(28.0f);
        int L2 = hm.L(28.0f);
        int i5 = brb.Ti;
        ShapeDrawable c0 = brb.c0(L, L2, brb.w0(null, i5, false));
        wrb M = asb.M(i5);
        frameLayout.setBackground(c0);
        asb.j(frameLayout, c0, M, null, null);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(28.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(chat2);
        df0Var.g(chat2, rc0Var);
        frameLayout.addView(df0Var, dve.e(28, 28, 51));
        df0 df0Var2 = new df0(activity);
        df0Var2.setEmojiColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.z9, false), PorterDuff.Mode.SRC_IN));
        df0Var2.setAnimatedEmojiDrawable(wm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(df0Var2, dve.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        asb.W(yoaVar, brb.j5, null);
        yoaVar.setTextSize(13);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.l(str, false);
        yoaVar.setWidthWrapContent(true);
        frameLayout.addView(yoaVar, dve.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, dve.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = brb.G6;
        asb.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (nec.v(user2)) {
            textView.setText(nd6.M0(2131752877, null));
        } else if (user2 != null) {
            textView.setText(nd6.M0(2131752870, null));
        } else if (de2.V(chat3)) {
            textView.setText(nd6.M0(2131752876, null));
        } else {
            textView.setText(nd6.M0(2131752872, null));
        }
        textView.setTypeface(hm.o());
        m.addView(textView, dve.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        asb.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        op7.i(textView2);
        textView2.setText(uw3.m(hm.S2(nd6.a0(null, null, 2131752871, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, dve.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ye7.t1(i3).m4.N2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final qw7 qw7Var = new qw7(activity, null);
        qw7Var.setForceForceUseCenter(true);
        qw7Var.setText(nd6.M0(2131752875, null));
        qw7Var.setLeftPadding(hm.L(2.0f));
        asb.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        asb.C(editTextBoldCursor, brb.lg, null);
        asb.l(editTextBoldCursor, 36, brb.mg, null);
        editTextBoldCursor.setGravity(nd6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new ru0(qw7Var, editTextBoldCursor, (byte) 0));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(editTextBoldCursor, dve.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(qw7Var, dve.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new gj());
        editTextBoldCursor.addTextChangedListener(new uu0(editTextBoldCursor, f, qw7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            qw7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            asb.X(textView3, brb.B6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(nd6.M0(j >= 0 ? 2131752874 : 2131752873, null));
            textView3.setPadding(hm.L(14.0f), hm.L(7.0f), hm.L(14.0f), hm.L(27.0f));
            m.addView(textView3, dve.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), dve.c(12.0f, -1));
        }
        final c61 c61Var = new c61(null, activity, true);
        c61Var.i(textView.getText(), false, true);
        m.addView(c61Var, dve.o(-1, 48));
        i4.O = m;
        c61Var.setOnClickListener(new View.OnClickListener() { // from class: su0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c61 c61Var2 = c61.this;
                if (c61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    qw7 qw7Var2 = qw7Var;
                    qw7Var2.a(1.0f);
                    hm.A3(-6.0f, qw7Var2, null);
                    return;
                }
                c61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = ye7.t1(i7).p1(j2);
                setcustomverification.peer = ye7.t1(i7).k1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        setcustomverification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    setcustomverification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new fo0((Object) c61Var2, (Object) i4, (Object) qu0Var, (byte) 6));
            }
        });
        i4.Q0 = true;
        i4.R0 = true;
        i4.show();
        return true;
    }

    @Override // lub
    public final void run() {
        io6 io6Var = (io6) this.d;
        io6Var.e1.set(((rb3) io6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    if (j <= 0) {
                        long j2 = -j;
                        TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = N0.title;
                        if (str != null && str.equals(obj3)) {
                            ieVar.dismiss();
                            break;
                        } else {
                            N0.title = obj3;
                            op7.f(i2).k(2, 16);
                            ye7.t1(i2).A(j2, obj3, null);
                            op7.e().k(op7.S4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                        String obj4 = editText.getText().toString();
                        String obj5 = editText2.getText().toString();
                        String str2 = Y1.first_name;
                        String str3 = Y1.last_name;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(obj4) && str3.equals(obj5)) {
                            ieVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            Y1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            Y1.last_name = obj5;
                            TLRPC.User Y12 = ye7.t1(i2).Y1(Long.valueOf(aec.h(i2).e()));
                            if (Y12 != null) {
                                Y12.first_name = updateprofile.first_name;
                                Y12.last_name = updateprofile.last_name;
                            }
                            aec.h(i2).u(true);
                            op7.f(i2).k(47, new Object[0]);
                            op7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new dg2(b2));
                            op7.e().k(op7.S4, 3, Long.valueOf(j));
                        }
                    }
                    ieVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ye7.t1(i2).p1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new ex0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                op7.f(i2).k(op7.Z4, new Object[0]);
                iu6.d0(i2).l2(iu6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ gg(bl3 bl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.a = (byte) 1;
        this.d = bl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ gg(io6 io6Var, ByteBuffer byteBuffer, long j, int i) {
        this.a = (byte) 4;
        this.d = io6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ gg(EditText editText, long j, int i, EditText editText2) {
        this.a = (byte) 0;
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    public /* synthetic */ gg(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
        this.b = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
