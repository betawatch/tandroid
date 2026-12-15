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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements vd, hm3, j1c, ResultCallback {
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

    @Override // hm3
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
                        TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(j2));
                        String obj3 = editText.getText().toString();
                        String str = M0.title;
                        if (str != null && str.equals(obj3)) {
                            deVar.dismiss();
                            break;
                        } else {
                            M0.title = obj3;
                            ov7.f(i2).k(2, 16);
                            ij7.s1(i2).A(j2, obj3, null);
                            ov7.e().k(ov7.U4, 3, Long.valueOf(j));
                        }
                    } else {
                        TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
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
                            TLRPC.User X12 = ij7.s1(i2).X1(Long.valueOf(wkc.h(i2).e()));
                            if (X12 != null) {
                                X12.first_name = updateprofile.first_name;
                                X12.last_name = updateprofile.last_name;
                            }
                            wkc.h(i2).u(true);
                            ov7.f(i2).k(49, new Object[0]);
                            ov7.f(i2).k(2, 1);
                            ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2));
                            ov7.e().k(ov7.U4, 3, Long.valueOf(j));
                        }
                    }
                    deVar.dismiss();
                    break;
                }
                break;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ij7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new nx0(i2, b2), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                ov7.f(i2).k(ov7.b5, new Object[0]);
                my6.d0(i2).l2(my6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        a1c a1cVar = (a1c) this.d;
        ug2 ug2Var = (ug2) this.e;
        Pair pair = (Pair) obj;
        if (pair == null || ((Long) pair.first).longValue() != this.c) {
            return;
        }
        Drawable drawable = ug2Var.b;
        if (drawable instanceof un7) {
            un7 un7Var = (un7) drawable;
            un7Var.v(this.b >= 0 ? 100 : -100, a1c.f((Bitmap) pair.second));
            un7Var.w(a1cVar.M);
        }
        a1cVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        boolean z3;
        Activity activity;
        String str;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.Chat chat2;
        nm3 nm3Var2 = (nm3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((vl7) arrayList.get(0)).a;
        Activity parentActivity = nm3Var2.getParentActivity();
        final int i3 = this.b;
        final zu0 zu0Var = new zu0(s9cVar, nm3Var2, j, i3);
        if (parentActivity == null) {
            return true;
        }
        ij7 s1 = ij7.s1(i3);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        if (j >= 0) {
            TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(j));
            str = klc.l(X1);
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
            TLRPC.Chat M0 = ij7.s1(i3).M0(Long.valueOf(-j));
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
        final vy0 i4 = zs8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout k = zu2.k(activity, z4 ? 1 : 0);
        TLRPC.User user2 = user;
        TLRPC.Chat chat3 = chat;
        k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i5 = vxb.Li;
        ShapeDrawable Z = vxb.Z(M, M2, vxb.v0(null, i5, false));
        tyb M3 = xyb.M(i5);
        frameLayout.setBackground(Z);
        xyb.j(frameLayout, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.k(chat2);
        mf0Var.g(chat2, ad0Var);
        frameLayout.addView(mf0Var, x2f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.t9, false), PorterDuff.Mode.SRC_IN));
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i3, botVerifierSettings.icon, null, 3));
        frameLayout.addView(mf0Var2, x2f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        sva svaVar = new sva(activity);
        xyb.W(svaVar, vxb.d5, null);
        svaVar.setTextSize(13);
        svaVar.setEllipsizeByGradient(true);
        svaVar.l(str, false);
        svaVar.setWidthWrapContent(true);
        frameLayout.addView(svaVar, x2f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        k.addView(frameLayout, x2f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i6 = vxb.A6;
        xyb.X(textView, i6, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (klc.v(user2)) {
            textView.setText(fi6.M0(2131752903, null));
        } else if (user2 != null) {
            textView.setText(fi6.M0(2131752896, null));
        } else if (bf2.V(chat3)) {
            textView.setText(fi6.M0(2131752902, null));
        } else {
            textView.setText(fi6.M0(2131752898, null));
        }
        textView.setTypeface(bm.o());
        k.addView(textView, x2f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        xyb.X(textView2, i6, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        ov7.i(textView2);
        textView2.setText(oy3.m(bm.V2(fi6.a0(null, null, 2131752897, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        k.addView(textView2, x2f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ij7.s1(i3).n4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final t28 t28Var = new t28(activity, null);
        t28Var.setForceForceUseCenter(true);
        t28Var.setText(fi6.M0(2131752901, null));
        t28Var.setLeftPadding(bm.M(2.0f));
        xyb.X(editTextBoldCursor, i6, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        xyb.C(editTextBoldCursor, vxb.fg, null);
        xyb.l(editTextBoldCursor, 36, vxb.gg, null);
        editTextBoldCursor.setGravity(fi6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(t28Var, editTextBoldCursor, (byte) 0));
        t28Var.e(editTextBoldCursor);
        t28Var.addView(editTextBoldCursor, x2f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        k.addView(t28Var, x2f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new aj());
        editTextBoldCursor.addTextChangedListener(new dv0(editTextBoldCursor, f, t28Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            t28Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            xyb.X(textView3, vxb.v6, null);
            textView3.setTextSize(1, 12.0f);
            textView3.setText(fi6.M0(j >= 0 ? 2131752900 : 2131752899, null));
            textView3.setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(14.0f), bm.M(27.0f));
            k.addView(textView3, x2f.c(-2.0f, -1));
        } else {
            k.addView(new View(activity), x2f.c(12.0f, -1));
        }
        final o61 o61Var = new o61(null, activity, true);
        o61Var.i(textView.getText(), false, true);
        k.addView(o61Var, x2f.o(-1, 48));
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
                    t28 t28Var2 = t28Var;
                    t28Var2.a(1.0f);
                    bm.D3(-6.0f, t28Var2, null);
                    return;
                }
                o61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i7 = i3;
                setcustomverification.bot = ij7.s1(i7).o1(j2);
                setcustomverification.peer = ij7.s1(i7).j1(j);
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

    @Override // j1c
    public final void run() {
        at6 at6Var = (at6) this.d;
        at6Var.e1.set(((ed3) at6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ ag(nm3 nm3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = nm3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public /* synthetic */ ag(at6 at6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = at6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ ag(a1c a1cVar, long j, ug2 ug2Var, int i) {
        this.d = a1cVar;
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
