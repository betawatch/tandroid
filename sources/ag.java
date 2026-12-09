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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements vd, vl3, xzb, ResultCallback {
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

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // vd
    public final void m(de deVar, int i) {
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
                        TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            deVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            dv7.f(i2).k(2, 16);
                            xi7.s1(i2).A(j2, obj3, null);
                            dv7.e().k(dv7.U4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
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
                            TLRPC.User X12 = xi7.s1(i2).X1(Long.valueOf(njc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            njc.h(i2).u(true);
                            dv7.f(i2).k(49, new Object[0]);
                            dv7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new wg2(b2));
                            dv7.e().k(dv7.U4, 3, Long.valueOf(j));
                        }
                    }
                    deVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = xi7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new nx0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                dv7.f(i2).k(dv7.b5, new Object[0]);
                dy6.d0(i2).l2(dy6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ozb ozbVar = (ozb) this.d;
        mg2 mg2Var = (mg2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = mg2Var.b;
        if (drawable instanceof kn7) {
            kn7 kn7Var = (kn7) drawable;
            kn7Var.u(this.b >= 0 ? 100 : -100, ozb.f((Bitmap) pair.second));
            kn7Var.v(ozbVar.M);
        }
        ozbVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        bm3 bm3Var2 = (bm3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((ll7) arrayList.get(0)).a;
        Activity parentActivity = bm3Var2.getParentActivity();
        final int i3 = this.b;
        final zu0 zu0Var = new zu0(f8cVar, bm3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        xi7 s1 = xi7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = xi7.s1(i3).X1(Long.valueOf(j));
            str = bkc.l(X1);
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
            TLRPC.Chat M0 = xi7.s1(i3).M0(Long.valueOf(-j));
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
        final vy0 i4 = js8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = lu2.l(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        l.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i5 = nwb.Ri;
        ShapeDrawable c0 = nwb.c0(M, M2, nwb.x0(null, i5, false));
        hxb M3 = lxb.M(i5);
        frameLayout.setBackground(c0);
        lxb.j(frameLayout, c0, M3, null, null);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(28.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(chat2);
        lf0Var.g(chat2, zc0Var);
        frameLayout.addView(lf0Var, k1f.e(28, 28, 51));
        lf0 lf0Var2 = new lf0(activity);
        lf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(nwb.x0(null, nwb.z9, false), PorterDuff.Mode.SRC_IN));
        lf0Var2.setAnimatedEmojiDrawable(qm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(lf0Var2, k1f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        qua quaVar = new qua(activity);
        lxb.W(quaVar, nwb.j5, null);
        quaVar.setTextSize(13);
        quaVar.setEllipsizeByGradient(true);
        quaVar.l(str, false);
        quaVar.setWidthWrapContent(true);
        frameLayout.addView(quaVar, k1f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, k1f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = nwb.G6;
        lxb.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (bkc.v(user2)) {
            textView.setText(kh6.M0(2131752902, null));
        } else if (user2 != null) {
            textView.setText(kh6.M0(2131752895, null));
        } else if (we2.V(chat3)) {
            textView.setText(kh6.M0(2131752901, null));
        } else {
            textView.setText(kh6.M0(2131752897, null));
        }
        textView.setTypeface(bm.o());
        l.addView(textView, k1f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        lxb.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        dv7.i(textView2);
        textView2.setText(dy3.m(bm.V2(kh6.a0(null, null, 2131752896, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, k1f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = xi7.s1(i3).n4.Q2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final c28 c28Var = new c28(activity, null);
        c28Var.setForceForceUseCenter(true);
        c28Var.setText(kh6.M0(2131752900, null));
        c28Var.setLeftPadding(bm.M(2.0f));
        lxb.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        lxb.C(editTextBoldCursor, nwb.lg, null);
        lxb.l(editTextBoldCursor, 36, nwb.mg, null);
        editTextBoldCursor.setGravity(kh6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(c28Var, editTextBoldCursor, (byte) 0));
        c28Var.e(editTextBoldCursor);
        c28Var.addView(editTextBoldCursor, k1f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(c28Var, k1f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new aj());
        editTextBoldCursor.addTextChangedListener(new dv0(editTextBoldCursor, f, c28Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            c28Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            lxb.X(textView3, nwb.B6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(kh6.M0(j >= 0 ? 2131752899 : 2131752898, null));
            textView3.setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(14.0f), bm.M(27.0f));
            l.addView(textView3, k1f.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), k1f.c(12.0f, -1));
        }
        final l61 l61Var = new l61(null, activity, true);
        l61Var.i(textView.getText(), false, true);
        l.addView(l61Var, k1f.o(-1, 48));
        i4.N = l;
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: bv0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    c28 c28Var2 = c28Var;
                    c28Var2.a(1.0f);
                    bm.D3(-6.0f, c28Var2, null);
                    return;
                }
                l61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = xi7.s1(i7).o1(j2);
                setcustomverification.peer = xi7.s1(i7).j1(j);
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
                ConnectionsManager.getInstance(i7).sendRequest(setcustomverification, new no0(l61Var2, i4, zu0Var, (byte) 6));
            }
        });
        i4.O0 = true;
        i4.P0 = true;
        i4.show();
        return true;
    }

    @Override // xzb
    public final void run() {
        gs6 gs6Var = (gs6) this.d;
        gs6Var.e1.set(((sc3) gs6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ag(bm3 bm3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = bm3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ag(gs6 gs6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = gs6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ag(ozb ozbVar, long j, mg2 mg2Var, int i) {
        this.d = ozbVar;
        this.c = j;
        this.e = mg2Var;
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
