// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class j77 extends o54 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final h77 F0;
    public y67 G0;
    public y67 H0;
    public y67 I0;
    public y67 J0;
    public y67 K0;
    public y67 L0;
    public y67 M0;
    public y67 N0;
    public final b77 s0;
    public final c77 t0;
    public final ArrayList u0;
    public final u77 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public j77(Context context, PointF pointF, ArrayList arrayList, em0 em0Var, boolean z, y00 y00Var) {
        super(context, pointF);
        ew4 ew4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = etb.I.o();
        this.E0 = new SparseIntArray();
        d18 d18Var = (d18) this;
        this.F0 = new h77(d18Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = (z77) arrayList.get(i);
            TLRPC.Message message2 = z77Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = ddb.C(z77Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = z77Var.K1;
                z77 z77Var2 = new z77(i3, message, z77Var.C, fg7.s1(i3).d, fg7.s1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                z77Var2.K5();
                this.u0.add(z77Var2);
            }
            tL_messageService.id = message2.id;
            tL_messageService.from_id = message2.from_id;
            tL_messageService.peer_id = message2.peer_id;
            tL_messageService.date = message2.date;
            tL_messageService.expire_date = message2.expire_date;
            tL_messageService.action = message2.action;
            tL_messageService.message = message2.message;
            tL_messageService.media = message2.media;
            tL_messageService.flags = message2.flags;
            tL_messageService.flags2 = message2.flags2;
            tL_messageService.rich_message = message2.rich_message;
            tL_messageService.translatedRichMessage = message2.translatedRichMessage;
            tL_messageService.mentioned = message2.mentioned;
            tL_messageService.media_unread = message2.media_unread;
            tL_messageService.out = message2.out;
            tL_messageService.unread = message2.unread;
            tL_messageService.entities = message2.entities;
            tL_messageService.via_bot_name = message2.via_bot_name;
            tL_messageService.reply_markup = message2.reply_markup;
            tL_messageService.views = message2.views;
            tL_messageService.forwards = message2.forwards;
            tL_messageService.replies = message2.replies;
            tL_messageService.edit_date = message2.edit_date;
            tL_messageService.silent = message2.silent;
            tL_messageService.post = message2.post;
            tL_messageService.from_scheduled = message2.from_scheduled;
            tL_messageService.legacy = message2.legacy;
            tL_messageService.edit_hide = message2.edit_hide;
            tL_messageService.pinned = message2.pinned;
            tL_messageService.fwd_from = message2.fwd_from;
            tL_messageService.via_bot_id = message2.via_bot_id;
            tL_messageService.reply_to = message2.reply_to;
            tL_messageService.post_author = message2.post_author;
            tL_messageService.grouped_id = message2.grouped_id;
            tL_messageService.reactions = message2.reactions;
            tL_messageService.restriction_reason = message2.restriction_reason;
            tL_messageService.ttl_period = message2.ttl_period;
            tL_messageService.noforwards = message2.noforwards;
            tL_messageService.invert_media = message2.invert_media;
            tL_messageService.send_state = message2.send_state;
            tL_messageService.fwd_msg_id = message2.fwd_msg_id;
            tL_messageService.attachPath = message2.attachPath;
            tL_messageService.params = message2.params;
            tL_messageService.random_id = message2.random_id;
            tL_messageService.local_id = message2.local_id;
            tL_messageService.dialog_id = message2.dialog_id;
            tL_messageService.ttl = message2.ttl;
            tL_messageService.destroyTime = message2.destroyTime;
            tL_messageService.destroyTimeMillis = message2.destroyTimeMillis;
            tL_messageService.layer = message2.layer;
            tL_messageService.seq_in = message2.seq_in;
            tL_messageService.seq_out = message2.seq_out;
            tL_messageService.with_my_score = message2.with_my_score;
            tL_messageService.replyMessage = message2.replyMessage;
            tL_messageService.reqId = message2.reqId;
            tL_messageService.realId = message2.realId;
            tL_messageService.stickerVerified = message2.stickerVerified;
            tL_messageService.isThreadMessage = message2.isThreadMessage;
            tL_messageService.voiceTranscription = message2.voiceTranscription;
            tL_messageService.voiceTranscriptionOpen = message2.voiceTranscriptionOpen;
            tL_messageService.voiceTranscriptionRated = message2.voiceTranscriptionRated;
            tL_messageService.voiceTranscriptionFinal = message2.voiceTranscriptionFinal;
            tL_messageService.voiceTranscriptionForce = message2.voiceTranscriptionForce;
            tL_messageService.voiceTranscriptionId = message2.voiceTranscriptionId;
            tL_messageService.premiumEffectWasPlayed = message2.premiumEffectWasPlayed;
            tL_messageService.originalLanguage = message2.originalLanguage;
            tL_messageService.translatedToLanguage = message2.translatedToLanguage;
            tL_messageService.translatedText = message2.translatedText;
            tL_messageService.replyStory = message2.replyStory;
            message = tL_messageService;
            C = ddb.C(z77Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = z77Var.K1;
            z77 z77Var22 = new z77(i32, message, z77Var.C, fg7.s1(i32).d, fg7.s1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            z77Var22.K5();
            this.u0.add(z77Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            u77 u77Var = new u77();
            this.v0 = u77Var;
            u77Var.d.addAll(this.u0);
            u77Var.a = ((z77) this.u0.get(0)).c1();
            u77Var.a();
        }
        b77 b77Var = new b77(d18Var, context);
        this.s0 = b77Var;
        addView(b77Var, vxe.c(-1.0f, -1));
        c77 c77Var = new c77(d18Var, context, this.F0);
        this.t0 = c77Var;
        c77Var.setAdapter(new f77(d18Var, context, em0Var, y00Var, z));
        g77 g77Var = new g77(d18Var, b);
        byte b2 = 8;
        g77Var.O = new nr1(d18Var, b2);
        c77Var.setLayoutManager(g77Var);
        c77Var.i(new or1(b2));
        b77Var.addView(c77Var, vxe.c(-1.0f, -1));
        if (y00Var != null && y00Var.g) {
            dl3 dl3Var = new dl3(d18Var, (byte) 26);
            ew4 ew4Var2 = new ew4((Object) d18Var, (byte) 18);
            y00Var.b = dl3Var;
            y00Var.c = ew4Var2;
            TextureView textureView = (TextureView) y00Var.a;
            if (textureView != null) {
                dl3Var.a(textureView);
            }
            if (y00Var.d && (ew4Var = (ew4) y00Var.c) != null) {
                ew4Var.a(Integer.valueOf(y00Var.e), Integer.valueOf(y00Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yc2 getCell() {
        c77 c77Var = this.t0;
        if (c77Var == null) {
            return null;
        }
        for (int i = 0; i < c77Var.getChildCount(); i++) {
            if (c77Var.getChildAt(i) instanceof yc2) {
                return (yc2) c77Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // o54
    public final n54 a() {
        return new i77(this, getContext());
    }

    @Override // o54
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // o54
    public ra9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ra9();
        }
        float scaleX = viewGroup.getScaleX();
        return new ra9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - gl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - gl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + gl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + gl.M(71.0f));
    }

    @Override // o54
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (((z77) r0.get(0)).U == 1) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        b77 b77Var = this.s0;
        b77Var.measure(i, i2);
        setMeasuredDimension(b77Var.getMeasuredWidth(), b77Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - gl.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - gl.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * gl.M(19.0f);
            }
            setPosition(position);
            this.C0 = false;
        }
    }

    public final float r(RectF rectF) {
        float y;
        float f;
        float f2;
        float f3;
        float f4 = 2.1474836E9f;
        float f5 = -2.1474836E9f;
        int i = 0;
        float f6 = 2.1474836E9f;
        float f7 = -2.1474836E9f;
        while (true) {
            c77 c77Var = this.t0;
            if (i >= c77Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return gl.M(wja.U0);
            }
            View childAt = c77Var.getChildAt(i);
            boolean z = childAt instanceof yc2;
            b77 b77Var = this.s0;
            if (z) {
                yc2 yc2Var = (yc2) childAt;
                if (yc2Var.getMessageObject() == null || !yc2Var.getMessageObject().g4() || yc2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + b77Var.getX() + yc2Var.getBackgroundDrawableLeft() + gl.M(1.0f);
                    if (this.v0 == null) {
                        x += gl.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + b77Var.getX()) + yc2Var.getBackgroundDrawableRight()) - gl.M(1.66f);
                    float M = gl.M(2.0f) + childAt.getY() + b77Var.getY() + yc2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + b77Var.getY()) + yc2Var.getBackgroundDrawableBottom()) - gl.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = yc2Var.getX() + b77Var.getX() + yc2Var.getPhotoImage().L0;
                    f2 = yc2Var.getPhotoImage().w() + yc2Var.getX() + b77Var.getX();
                    f3 = yc2Var.getY() + b77Var.getY() + yc2Var.getPhotoImage().M0;
                    y = yc2Var.getPhotoImage().x() + yc2Var.getY() + b77Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof rl1) {
                rl1 rl1Var = (rl1) childAt;
                if (rl1Var.S()) {
                    float x3 = rl1Var.getX() + b77Var.getX() + rl1Var.getBoundsLeft();
                    float x4 = rl1Var.getX() + b77Var.getX() + rl1Var.getBoundsRight();
                    float y2 = rl1Var.getY() + b77Var.getY();
                    float y3 = rl1Var.getY() + b77Var.getY() + rl1Var.getMeasuredHeight();
                    f4 = Math.min(Math.min(f4, x3), x4);
                    f7 = Math.max(Math.max(f7, x3), x4);
                    f6 = Math.min(Math.min(f6, y2), y3);
                    f5 = Math.max(Math.max(f5, y2), y3);
                }
            }
            i++;
        }
    }

    public final void s() {
        c77 c77Var = this.t0;
        c77Var.invalidate();
        for (int i = 0; i < c77Var.getChildCount(); i++) {
            c77Var.getChildAt(i).invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[LOOP:1: B:36:0x00a4->B:38:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setupTheme(ddb ddbVar) {
        SparseIntArray R0;
        int[] iArr;
        int i;
        ctb i2;
        if (ddbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (etb.O0(string) == null || etb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (etb.O0(string2) == null || !etb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        dtb dtbVar = etb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (dtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = ddbVar.y0;
            this.D0 = z;
            dtb O0 = !z ? etb.O0(str2) : etb.O0(str);
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? etb.R0(null, str3, strArr) : etb.R0(new File(O0.b), null, strArr);
            this.E0.clear();
            iArr = etb.hm;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.E0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < R0.size(); i++) {
                this.E0.put(R0.keyAt(i), R0.valueAt(i));
            }
            i2 = O0.i(false);
            if (i2 != null) {
                i2.d(R0, this.E0);
            }
            s();
        }
        str = string;
        boolean z2 = ddbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = etb.hm;
        if (iArr != null) {
        }
        while (i < R0.size()) {
        }
        i2 = O0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
