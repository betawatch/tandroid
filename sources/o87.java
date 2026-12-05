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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class o87 extends j64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final m87 F0;
    public d87 G0;
    public d87 H0;
    public d87 I0;
    public d87 J0;
    public d87 K0;
    public d87 L0;
    public d87 M0;
    public d87 N0;
    public final g87 s0;
    public final h87 t0;
    public final ArrayList u0;
    public final z87 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public o87(Context context, PointF pointF, ArrayList arrayList, rm0 rm0Var, boolean z, m10 m10Var) {
        super(context, pointF);
        ix4 ix4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = lvb.I.o();
        this.E0 = new SparseIntArray();
        a38 a38Var = (a38) this;
        this.F0 = new m87(a38Var);
        setRotation(0.0f);
        setScale(1.0f);
        byte b = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            e97 e97Var = (e97) arrayList.get(i);
            TLRPC.Message message2 = e97Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = lfb.C(e97Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = e97Var.K1;
                e97 e97Var2 = new e97(i3, message, e97Var.C, kh7.s1(i3).d, kh7.s1(e97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                e97Var2.M5();
                this.u0.add(e97Var2);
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
            C = lfb.C(e97Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = e97Var.K1;
            e97 e97Var22 = new e97(i32, message, e97Var.C, kh7.s1(i32).d, kh7.s1(e97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            e97Var22.M5();
            this.u0.add(e97Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            z87 z87Var = new z87();
            this.v0 = z87Var;
            z87Var.d.addAll(this.u0);
            z87Var.a = ((e97) this.u0.get(0)).d1();
            z87Var.a();
        }
        g87 g87Var = new g87(a38Var, context);
        this.s0 = g87Var;
        addView(g87Var, j0f.c(-1.0f, -1));
        h87 h87Var = new h87(a38Var, context, this.F0);
        this.t0 = h87Var;
        h87Var.setAdapter(new k87(a38Var, context, rm0Var, m10Var, z));
        l87 l87Var = new l87(a38Var, b);
        byte b2 = 8;
        l87Var.O = new as1(a38Var, b2);
        h87Var.setLayoutManager(l87Var);
        h87Var.i(new bs1(b2));
        g87Var.addView(h87Var, j0f.c(-1.0f, -1));
        if (m10Var != null && m10Var.g) {
            wl3 wl3Var = new wl3(a38Var, (byte) 26);
            ix4 ix4Var2 = new ix4((Object) a38Var, (byte) 18);
            m10Var.b = wl3Var;
            m10Var.c = ix4Var2;
            TextureView textureView = (TextureView) m10Var.a;
            if (textureView != null) {
                wl3Var.a(textureView);
            }
            if (m10Var.d && (ix4Var = (ix4) m10Var.c) != null) {
                ix4Var.a(Integer.valueOf(m10Var.e), Integer.valueOf(m10Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ld2 getCell() {
        h87 h87Var = this.t0;
        if (h87Var == null) {
            return null;
        }
        for (int i = 0; i < h87Var.getChildCount(); i++) {
            if (h87Var.getChildAt(i) instanceof ld2) {
                return (ld2) h87Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // j64
    public final i64 a() {
        return new n87(this, getContext());
    }

    @Override // j64
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // j64
    public rc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new rc9();
        }
        float scaleX = viewGroup.getScaleX();
        return new rc9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - pl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - pl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + pl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + pl.M(71.0f));
    }

    @Override // j64
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (((e97) r0.get(0)).U == 1) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        g87 g87Var = this.s0;
        g87Var.measure(i, i2);
        setMeasuredDimension(g87Var.getMeasuredWidth(), g87Var.getMeasuredHeight());
        k();
        if (this.C0) {
            ArrayList arrayList = this.u0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - pl.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - pl.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * pl.M(19.0f);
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
            h87 h87Var = this.t0;
            if (i >= h87Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return pl.M(tla.T0);
            }
            View childAt = h87Var.getChildAt(i);
            boolean z = childAt instanceof ld2;
            g87 g87Var = this.s0;
            if (z) {
                ld2 ld2Var = (ld2) childAt;
                if (ld2Var.getMessageObject() == null || !ld2Var.getMessageObject().h4() || ld2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + g87Var.getX() + ld2Var.getBackgroundDrawableLeft() + pl.M(1.0f);
                    if (this.v0 == null) {
                        x += pl.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + g87Var.getX()) + ld2Var.getBackgroundDrawableRight()) - pl.M(1.66f);
                    float M = pl.M(2.0f) + childAt.getY() + g87Var.getY() + ld2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + g87Var.getY()) + ld2Var.getBackgroundDrawableBottom()) - pl.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = ld2Var.getX() + g87Var.getX() + ld2Var.getPhotoImage().L0;
                    f2 = ld2Var.getPhotoImage().w() + ld2Var.getX() + g87Var.getX();
                    f3 = ld2Var.getY() + g87Var.getY() + ld2Var.getPhotoImage().M0;
                    y = ld2Var.getPhotoImage().x() + ld2Var.getY() + g87Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof em1) {
                em1 em1Var = (em1) childAt;
                if (em1Var.S()) {
                    float x3 = em1Var.getX() + g87Var.getX() + em1Var.getBoundsLeft();
                    float x4 = em1Var.getX() + g87Var.getX() + em1Var.getBoundsRight();
                    float y2 = em1Var.getY() + g87Var.getY();
                    float y3 = em1Var.getY() + g87Var.getY() + em1Var.getMeasuredHeight();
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
        h87 h87Var = this.t0;
        h87Var.invalidate();
        for (int i = 0; i < h87Var.getChildCount(); i++) {
            h87Var.getChildAt(i).invalidate();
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
    public void setupTheme(lfb lfbVar) {
        SparseIntArray R0;
        int[] iArr;
        int i;
        jvb i2;
        if (lfbVar == null) {
            this.E0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (lvb.O0(string) == null || lvb.O0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (lvb.O0(string2) == null || !lvb.O0(string2).o()) {
            string2 = "Dark Blue";
        }
        kvb kvbVar = lvb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (kvbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = lfbVar.y0;
            this.D0 = z;
            kvb O0 = !z ? lvb.O0(str2) : lvb.O0(str);
            String[] strArr = new String[1];
            String str3 = O0.d;
            R0 = str3 == null ? lvb.R0(null, str3, strArr) : lvb.R0(new File(O0.b), null, strArr);
            this.E0.clear();
            iArr = lvb.hm;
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
        boolean z2 = lfbVar.y0;
        this.D0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = O0.d;
        if (str32 == null) {
        }
        this.E0.clear();
        iArr = lvb.hm;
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
