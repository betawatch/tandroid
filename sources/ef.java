// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef implements ed, sk3, nwb, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ef(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // sk3
    public final boolean F() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ewb ewbVar = (ewb) this.d;
        qf2 qf2Var = (qf2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = qf2Var.b;
        if (drawable instanceof tk7) {
            tk7 tk7Var = (tk7) drawable;
            tk7Var.r(this.b >= 0 ? 100 : -100, ewb.f((Bitmap) pair.second));
            tk7Var.s(ewbVar.M);
        }
        ewbVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        yk3 yk3Var2 = (yk3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((ui7) arrayList.get(0)).a;
        Activity parentActivity = yk3Var2.getParentActivity();
        final int i3 = this.b;
        final cu0 cu0Var = new cu0(y4cVar, yk3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        fg7 s1 = fg7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(j));
            str = rgc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                hu0.a(parentActivity, i3, j2, j, botVerifierSettings, cu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            chat2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                hu0.a(activity, i3, j2, j, botVerifierSettings, cu0Var);
                return true;
            }
            i3 = i3;
            chat = M0;
            user = null;
            chat2 = M0;
        }
        boolean z4 = z3;
        final yx0 i4 = zo8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = nf4.l(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        l.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(28.0f);
        int M2 = gl.M(28.0f);
        int i5 = etb.Ti;
        ShapeDrawable c0 = etb.c0(M, M2, etb.w0(null, i5, false));
        ytb M3 = cub.M(i5);
        frameLayout.setBackground(c0);
        cub.j(frameLayout, c0, M3, null, null);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setRoundRadius(gl.M(28.0f));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(chat2);
        ne0Var.g(chat2, bc0Var);
        frameLayout.addView(ne0Var, vxe.e(28, 28, 51));
        ne0 ne0Var2 = new ne0(activity);
        ne0Var2.setEmojiColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.z9, false), PorterDuff.Mode.SRC_IN));
        ne0Var2.setAnimatedEmojiDrawable(vl.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(ne0Var2, vxe.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        era eraVar = new era(activity);
        cub.W(eraVar, etb.j5, null);
        eraVar.setTextSize(13);
        eraVar.setEllipsizeByGradient(true);
        eraVar.l(str, false);
        eraVar.setWidthWrapContent(true);
        frameLayout.addView(eraVar, vxe.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, vxe.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = etb.G6;
        cub.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (rgc.v(user2)) {
            textView.setText(ue6.M0(2131752901, null));
        } else if (user2 != null) {
            textView.setText(ue6.M0(2131752894, null));
        } else if (ae2.V(chat3)) {
            textView.setText(ue6.M0(2131752900, null));
        } else {
            textView.setText(ue6.M0(2131752896, null));
        }
        textView.setTypeface(gl.o());
        l.addView(textView, vxe.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        cub.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        or7.i(textView2);
        textView2.setText(yw3.m(gl.T2(ue6.a0(null, null, 2131752895, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, vxe.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = fg7.s1(i3).l4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final sy7 sy7Var = new sy7(activity, null);
        sy7Var.setForceForceUseCenter(true);
        sy7Var.setText(ue6.M0(2131752899, null));
        sy7Var.setLeftPadding(gl.M(2.0f));
        cub.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        cub.C(editTextBoldCursor, etb.lg, null);
        cub.l(editTextBoldCursor, 36, etb.mg, null);
        editTextBoldCursor.setGravity(ue6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new du0(sy7Var, editTextBoldCursor, (byte) 0));
        sy7Var.e(editTextBoldCursor);
        sy7Var.addView(editTextBoldCursor, vxe.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(sy7Var, vxe.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new fi());
        editTextBoldCursor.addTextChangedListener(new gu0(editTextBoldCursor, f, sy7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            sy7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            cub.X(textView3, etb.B6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(ue6.M0(j >= 0 ? 2131752898 : 2131752897, null));
            textView3.setPadding(gl.M(14.0f), gl.M(7.0f), gl.M(14.0f), gl.M(27.0f));
            l.addView(textView3, vxe.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), vxe.c(12.0f, -1));
        }
        final o51 o51Var = new o51(null, activity, true);
        o51Var.i(textView.getText(), false, true);
        l.addView(o51Var, vxe.o(-1, 48));
        i4.N = l;
        o51Var.setOnClickListener(new View.OnClickListener() { // from class: eu0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o51 o51Var2 = o51.this;
                if (o51Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    sy7 sy7Var2 = sy7Var;
                    sy7Var2.a(1.0f);
                    gl.B3(-6.0f, sy7Var2, null);
                    return;
                }
                o51Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = fg7.s1(i7).o1(j2);
                setcustomverification.peer = fg7.s1(i7).j1(j);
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
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new qn0(o51Var2, i4, cu0Var, (byte) 6));
            }
        });
        i4.O0 = true;
        i4.P0 = true;
        i4.show();
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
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
                        TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            hdVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            or7.f(i2).k(2, 16);
                            fg7.s1(i2).A(j2, obj3, null);
                            or7.e().k(or7.S4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                        String obj4 = editText.getText().toString();
                        String obj5 = editText2.getText().toString();
                        String str2 = X1.first_name;
                        String str3 = X1.last_name;
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(obj4) && str3.equals(obj5)) {
                            hdVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            X1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            X1.last_name = obj5;
                            TLRPC.User X12 = fg7.s1(i2).X1(Long.valueOf(dgc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            dgc.h(i2).u(true);
                            or7.f(i2).k(47, new Object[0]);
                            or7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new ag2(b2));
                            or7.e().k(or7.S4, 3, Long.valueOf(j));
                        }
                    }
                    hdVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = fg7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new qw0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                or7.f(i2).k(or7.Z4, new Object[0]);
                nv6.d0(i2).l2(nv6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // nwb
    public final void run() {
        pp6 pp6Var = (pp6) this.d;
        pp6Var.e1.set(((pb3) pp6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ef(yk3 yk3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = yk3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ef(pp6 pp6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = pp6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ef(ewb ewbVar, long j, qf2 qf2Var, int i) {
        this.d = ewbVar;
        this.c = j;
        this.e = qf2Var;
        this.b = i;
    }

    public /* synthetic */ ef(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
