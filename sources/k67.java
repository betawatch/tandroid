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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class k67 extends t44 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final i67 F0;
    public a67 G0;
    public a67 H0;
    public a67 I0;
    public a67 J0;
    public a67 K0;
    public a67 L0;
    public a67 M0;
    public a67 N0;
    public final c67 s0;
    public final d67 t0;
    public final ArrayList u0;
    public final v67 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public k67(Context context, PointF pointF, ArrayList arrayList, tl0 tl0Var, boolean z, n00 n00Var) {
        super(context, pointF);
        iv4 iv4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = xrb.I.o();
        this.E0 = new SparseIntArray();
        yz7 yz7Var = (yz7) this;
        this.F0 = new i67(yz7Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            a77 a77Var = (a77) arrayList.get(i);
            TLRPC.Message message2 = a77Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = zbb.C(a77Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = a77Var.K1;
                a77 a77Var2 = new a77(i3, message, a77Var.C, ef7.s1(i3).d, ef7.s1(a77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                a77Var2.K5();
                this.u0.add(a77Var2);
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
            C = zbb.C(a77Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = a77Var.K1;
            a77 a77Var22 = new a77(i32, message, a77Var.C, ef7.s1(i32).d, ef7.s1(a77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            a77Var22.K5();
            this.u0.add(a77Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            v67 v67Var = new v67();
            this.v0 = v67Var;
            v67Var.d.addAll(this.u0);
            v67Var.a = ((a77) this.u0.get(0)).c1();
            v67Var.a();
        }
        c67 c67Var = new c67(yz7Var, context);
        this.s0 = c67Var;
        addView(c67Var, rwe.c(-1.0f, -1));
        d67 d67Var = new d67(yz7Var, context, this.F0);
        this.t0 = d67Var;
        d67Var.setAdapter(new g67(yz7Var, context, tl0Var, n00Var, z));
        h67 h67Var = new h67(yz7Var, b);
        byte b2 = 8;
        h67Var.O = new cr1(yz7Var, b2);
        d67Var.setLayoutManager(h67Var);
        d67Var.i(new dr1(b2));
        c67Var.addView(d67Var, rwe.c(-1.0f, -1));
        if (n00Var != null && n00Var.g) {
            lk3 lk3Var = new lk3(yz7Var, (byte) 26);
            iv4 iv4Var2 = new iv4((Object) yz7Var, (byte) 18);
            n00Var.b = lk3Var;
            n00Var.c = iv4Var2;
            TextureView textureView = (TextureView) n00Var.a;
            if (textureView != null) {
                lk3Var.a(textureView);
            }
            if (n00Var.d && (iv4Var = (iv4) n00Var.c) != null) {
                iv4Var.a(Integer.valueOf(n00Var.e), Integer.valueOf(n00Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public fc2 getCell() {
        d67 d67Var = this.t0;
        if (d67Var == null) {
            return null;
        }
        for (int i = 0; i < d67Var.getChildCount(); i++) {
            if (d67Var.getChildAt(i) instanceof fc2) {
                return (fc2) d67Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // t44
    public final s44 a() {
        return new j67(this, getContext());
    }

    @Override // t44
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // t44
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new o99();
        }
        float scaleX = viewGroup.getScaleX();
        return new o99(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - hl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - hl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + hl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + hl.M(71.0f));
    }

    @Override // t44
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (((a77) r0.get(0)).U == 1) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        c67 c67Var = this.s0;
        c67Var.measure(i, i2);
        setMeasuredDimension(c67Var.getMeasuredWidth(), c67Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - hl.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - hl.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * hl.M(19.0f);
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
            d67 d67Var = this.t0;
            if (i >= d67Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return hl.M(qia.U0);
            }
            View childAt = d67Var.getChildAt(i);
            boolean z = childAt instanceof fc2;
            c67 c67Var = this.s0;
            if (z) {
                fc2 fc2Var = (fc2) childAt;
                if (fc2Var.getMessageObject() == null || !fc2Var.getMessageObject().g4() || fc2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + c67Var.getX() + fc2Var.getBackgroundDrawableLeft() + hl.M(1.0f);
                    if (this.v0 == null) {
                        x += hl.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + c67Var.getX()) + fc2Var.getBackgroundDrawableRight()) - hl.M(1.66f);
                    float M = hl.M(2.0f) + childAt.getY() + c67Var.getY() + fc2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + c67Var.getY()) + fc2Var.getBackgroundDrawableBottom()) - hl.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = fc2Var.getX() + c67Var.getX() + fc2Var.getPhotoImage().L0;
                    f2 = fc2Var.getPhotoImage().w() + fc2Var.getX() + c67Var.getX();
                    f3 = fc2Var.getY() + c67Var.getY() + fc2Var.getPhotoImage().M0;
                    y = fc2Var.getPhotoImage().x() + fc2Var.getY() + c67Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof fl1) {
                fl1 fl1Var = (fl1) childAt;
                if (fl1Var.T()) {
                    float x3 = fl1Var.getX() + c67Var.getX() + fl1Var.getBoundsLeft();
                    float x4 = fl1Var.getX() + c67Var.getX() + fl1Var.getBoundsRight();
                    float y2 = fl1Var.getY() + c67Var.getY();
                    float y3 = fl1Var.getY() + c67Var.getY() + fl1Var.getMeasuredHeight();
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
        d67 d67Var = this.t0;
        d67Var.invalidate();
        for (int i = 0; i < d67Var.getChildCount(); i++) {
            d67Var.getChildAt(i).invalidate();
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
    public void setupTheme(zbb zbbVar) {
        SparseIntArray R0;
        int[] iArr;
        int i;
        vrb i2;
        if (zbbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (xrb.O0(string) == null || xrb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        wrb wrbVar = xrb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = zbbVar.y0;
            this.D0 = z;
            wrb O0 = !z ? xrb.O0(str2) : xrb.O0(str);
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? xrb.R0(null, str3, strArr) : xrb.R0(new File(O0.b), null, strArr);
            this.E0.clear();
            iArr = xrb.hm;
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
        boolean z2 = zbbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = xrb.hm;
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
