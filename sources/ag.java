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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements vd, im3, u1c, ResultCallback {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ag(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // vd
    public final void o(de deVar, int i) {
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
                        TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            deVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            uv7.f(i2).k(2, 16);
                            oj7.s1(i2).A(j2, obj3, null);
                            uv7.e().k(uv7.U4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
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
                            deVar.dismiss();
                            break;
                        } else {
                            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                            updateprofile.flags = 3;
                            updateprofile.first_name = obj4;
                            X1.first_name = obj4;
                            updateprofile.last_name = obj5;
                            X1.last_name = obj5;
                            TLRPC.User X12 = oj7.s1(i2).X1(Long.valueOf(ilc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            ilc.h(i2).u(true);
                            uv7.f(i2).k(49, new Object[0]);
                            uv7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2));
                            uv7.e().k(uv7.U4, 3, Long.valueOf(j));
                        }
                    }
                    deVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = oj7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new nx0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                uv7.f(i2).k(uv7.b5, new Object[0]);
                sy6.d0(i2).l2(sy6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        l1c l1cVar = (l1c) this.d;
        ug2 ug2Var = (ug2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ug2Var.b;
        if (drawable instanceof ao7) {
            ao7 ao7Var = (ao7) drawable;
            ao7Var.v(this.b >= 0 ? 100 : -100, l1c.f((Bitmap) pair.second));
            ao7Var.w(l1cVar.M);
        }
        l1cVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        om3 om3Var2 = (om3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((bm7) arrayList.get(0)).a;
        Activity parentActivity = om3Var2.getParentActivity();
        final int i3 = this.b;
        final zu0 zu0Var = new zu0(dacVar, om3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        oj7 s1 = oj7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(j));
            str = wlc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(parentActivity, i3, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            chat2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = oj7.s1(i3).M0(Long.valueOf(-j));
            str = M0 == null ? "" : M0.title;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(activity, i3, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            i3 = i3;
            chat = M0;
            user = null;
            chat2 = M0;
        }
        boolean z4 = z3;
        final vy0 i4 = ft8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout k = zu2.k(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i5 = gyb.Li;
        ShapeDrawable Z = gyb.Z(M, M2, gyb.v0(null, i5, false));
        ezb M3 = izb.M(i5);
        frameLayout.setBackground(Z);
        izb.j(frameLayout, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.k(chat2);
        mf0Var.g(chat2, ad0Var);
        frameLayout.addView(mf0Var, l3f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(mf0Var2, l3f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        yva yvaVar = new yva(activity);
        izb.W(yvaVar, gyb.d5, null);
        yvaVar.setTextSize(13);
        yvaVar.setEllipsizeByGradient(true);
        yvaVar.l(str, false);
        yvaVar.setWidthWrapContent(true);
        frameLayout.addView(yvaVar, l3f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        k.addView(frameLayout, l3f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = gyb.A6;
        izb.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (wlc.v(user2)) {
            textView.setText(ki6.M0(2131752903, null));
        } else if (user2 != null) {
            textView.setText(ki6.M0(2131752896, null));
        } else if (bf2.V(chat3)) {
            textView.setText(ki6.M0(2131752902, null));
        } else {
            textView.setText(ki6.M0(2131752898, null));
        }
        textView.setTypeface(bm.o());
        k.addView(textView, l3f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        izb.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        uv7.i(textView2);
        textView2.setText(ry3.m(bm.V2(ki6.a0(null, null, 2131752897, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        k.addView(textView2, l3f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = oj7.s1(i3).n4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final b38 b38Var = new b38(activity, null);
        b38Var.setForceForceUseCenter(true);
        b38Var.setText(ki6.M0(2131752901, null));
        b38Var.setLeftPadding(bm.M(2.0f));
        izb.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        izb.C(editTextBoldCursor, gyb.fg, null);
        izb.l(editTextBoldCursor, 36, gyb.gg, null);
        editTextBoldCursor.setGravity(ki6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(b38Var, editTextBoldCursor, (byte) 0));
        b38Var.e(editTextBoldCursor);
        b38Var.addView(editTextBoldCursor, l3f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        k.addView(b38Var, l3f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new aj());
        editTextBoldCursor.addTextChangedListener(new dv0(editTextBoldCursor, f, b38Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            b38Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            izb.X(textView3, gyb.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(ki6.M0(j >= 0 ? 2131752900 : 2131752899, null));
            textView3.setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(14.0f), bm.M(27.0f));
            k.addView(textView3, l3f.c(-2.0f, -1));
        } else {
            k.addView(new View(activity), l3f.c(12.0f, -1));
        }
        final o61 o61Var = new o61(null, activity, true);
        o61Var.i(textView.getText(), false, true);
        k.addView(o61Var, l3f.o(-1, 48));
        i4.N = k;
        o61Var.setOnClickListener(new View.OnClickListener() { // from class: bv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o61 o61Var2 = o61.this;
                if (o61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    b38 b38Var2 = b38Var;
                    b38Var2.a(1.0f);
                    bm.D3(-6.0f, b38Var2, null);
                    return;
                }
                o61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = oj7.s1(i7).o1(j2);
                setcustomverification.peer = oj7.s1(i7).j1(j);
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
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new oo0(o61Var2, i4, zu0Var, (byte) 6));
            }
        });
        i4.O0 = true;
        i4.P0 = true;
        i4.show();
        return true;
    }

    @Override // u1c
    public final void run() {
        ft6 ft6Var = (ft6) this.d;
        ft6Var.e1.set(((ed3) ft6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ag(om3 om3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = om3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ag(ft6 ft6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = ft6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ag(l1c l1cVar, long j, ug2 ug2Var, int i) {
        this.d = l1cVar;
        this.c = j;
        this.e = ug2Var;
        this.b = i;
    }

    public /* synthetic */ ag(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
