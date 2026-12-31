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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class l77 extends p54 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final j77 I0;
    public c77 J0;
    public c77 K0;
    public c77 L0;
    public c77 M0;
    public c77 N0;
    public c77 O0;
    public c77 P0;
    public c77 Q0;
    public final f77 v0;
    public final g77 w0;
    public final ArrayList x0;
    public final u77 y0;
    public boolean z0;

    public l77(Context context, PointF pointF, ArrayList arrayList, nn0 nn0Var, boolean z, k20 k20Var) {
        super(context, pointF);
        tw4 tw4Var;
        fac facVar;
        fac whcVar;
        Boolean C;
        jfc jfcVar;
        bnc bncVar;
        this.x0 = new ArrayList();
        byte b = 1;
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = ave.I.o();
        this.H0 = new SparseIntArray();
        y28 y28Var = (y28) this;
        this.I0 = new j77(y28Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = (z77) arrayList.get(i);
            fac facVar2 = z77Var.k;
            int i2 = facVar2.date;
            if (facVar2 instanceof thc) {
                whcVar = new thc();
            } else if (facVar2 instanceof whc) {
                whcVar = new whc();
            } else {
                facVar = facVar2;
                C = bbb.C(z77Var);
                if (C != null && C.booleanValue() && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                    facVar.from_id = bncVar;
                    facVar.peer_id = bncVar;
                    facVar.flags &= -5;
                    facVar.fwd_from = null;
                }
                facVar.voiceTranscriptionOpen = false;
                int i3 = z77Var.K1;
                z77 z77Var2 = new z77(i3, facVar, z77Var.C, gg7.w1(i3).d, gg7.w1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                z77Var2.b6();
                this.x0.add(z77Var2);
            }
            whcVar.id = facVar2.id;
            whcVar.from_id = facVar2.from_id;
            whcVar.peer_id = facVar2.peer_id;
            whcVar.date = facVar2.date;
            whcVar.expire_date = facVar2.expire_date;
            whcVar.action = facVar2.action;
            whcVar.message = facVar2.message;
            whcVar.media = facVar2.media;
            whcVar.flags = facVar2.flags;
            whcVar.flags2 = facVar2.flags2;
            whcVar.rich_message = facVar2.rich_message;
            whcVar.translatedRichMessage = facVar2.translatedRichMessage;
            whcVar.mentioned = facVar2.mentioned;
            whcVar.media_unread = facVar2.media_unread;
            whcVar.out = facVar2.out;
            whcVar.unread = facVar2.unread;
            whcVar.entities = facVar2.entities;
            whcVar.via_bot_name = facVar2.via_bot_name;
            whcVar.reply_markup = facVar2.reply_markup;
            whcVar.views = facVar2.views;
            whcVar.forwards = facVar2.forwards;
            whcVar.replies = facVar2.replies;
            whcVar.edit_date = facVar2.edit_date;
            whcVar.silent = facVar2.silent;
            whcVar.post = facVar2.post;
            whcVar.from_scheduled = facVar2.from_scheduled;
            whcVar.legacy = facVar2.legacy;
            whcVar.edit_hide = facVar2.edit_hide;
            whcVar.pinned = facVar2.pinned;
            whcVar.fwd_from = facVar2.fwd_from;
            whcVar.via_bot_id = facVar2.via_bot_id;
            whcVar.reply_to = facVar2.reply_to;
            whcVar.post_author = facVar2.post_author;
            whcVar.grouped_id = facVar2.grouped_id;
            whcVar.reactions = facVar2.reactions;
            whcVar.restriction_reason = facVar2.restriction_reason;
            whcVar.ttl_period = facVar2.ttl_period;
            whcVar.noforwards = facVar2.noforwards;
            whcVar.invert_media = facVar2.invert_media;
            whcVar.send_state = facVar2.send_state;
            whcVar.fwd_msg_id = facVar2.fwd_msg_id;
            whcVar.attachPath = facVar2.attachPath;
            whcVar.params = facVar2.params;
            whcVar.random_id = facVar2.random_id;
            whcVar.local_id = facVar2.local_id;
            whcVar.dialog_id = facVar2.dialog_id;
            whcVar.ttl = facVar2.ttl;
            whcVar.destroyTime = facVar2.destroyTime;
            whcVar.destroyTimeMillis = facVar2.destroyTimeMillis;
            whcVar.layer = facVar2.layer;
            whcVar.seq_in = facVar2.seq_in;
            whcVar.seq_out = facVar2.seq_out;
            whcVar.with_my_score = facVar2.with_my_score;
            whcVar.replyMessage = facVar2.replyMessage;
            whcVar.reqId = facVar2.reqId;
            whcVar.realId = facVar2.realId;
            whcVar.stickerVerified = facVar2.stickerVerified;
            whcVar.isThreadMessage = facVar2.isThreadMessage;
            whcVar.voiceTranscription = facVar2.voiceTranscription;
            whcVar.voiceTranscriptionOpen = facVar2.voiceTranscriptionOpen;
            whcVar.voiceTranscriptionRated = facVar2.voiceTranscriptionRated;
            whcVar.voiceTranscriptionFinal = facVar2.voiceTranscriptionFinal;
            whcVar.voiceTranscriptionForce = facVar2.voiceTranscriptionForce;
            whcVar.voiceTranscriptionId = facVar2.voiceTranscriptionId;
            whcVar.premiumEffectWasPlayed = facVar2.premiumEffectWasPlayed;
            whcVar.originalLanguage = facVar2.originalLanguage;
            whcVar.translatedToLanguage = facVar2.translatedToLanguage;
            whcVar.translatedText = facVar2.translatedText;
            whcVar.replyStory = facVar2.replyStory;
            facVar = whcVar;
            C = bbb.C(z77Var);
            if (C != null) {
                facVar.from_id = bncVar;
                facVar.peer_id = bncVar;
                facVar.flags &= -5;
                facVar.fwd_from = null;
            }
            facVar.voiceTranscriptionOpen = false;
            int i32 = z77Var.K1;
            z77 z77Var22 = new z77(i32, facVar, z77Var.C, gg7.w1(i32).d, gg7.w1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            z77Var22.b6();
            this.x0.add(z77Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            u77 u77Var = new u77();
            this.y0 = u77Var;
            u77Var.d.addAll(this.x0);
            u77Var.a = ((z77) this.x0.get(0)).h1();
            u77Var.a();
        }
        f77 f77Var = new f77(y28Var, context);
        this.v0 = f77Var;
        addView(f77Var, g2i.c(-1.0f, -1));
        g77 g77Var = new g77(y28Var, context, this.I0);
        this.w0 = g77Var;
        g77Var.setAdapter(new i77(y28Var, context, nn0Var, k20Var, z));
        qv qvVar = new qv(y28Var, b);
        qvVar.O = new rv(y28Var, (byte) 12);
        g77Var.setLayoutManager(qvVar);
        g77Var.i(new di3((byte) 8));
        f77Var.addView(g77Var, g2i.c(-1.0f, -1));
        if (k20Var != null && k20Var.g) {
            ol3 ol3Var = new ol3(y28Var, (byte) 28);
            tw4 tw4Var2 = new tw4((Object) y28Var, (byte) 18);
            k20Var.b = ol3Var;
            k20Var.c = tw4Var2;
            TextureView textureView = (TextureView) k20Var.a;
            if (textureView != null) {
                ol3Var.a(textureView);
            }
            if (k20Var.d && (tw4Var = (tw4) k20Var.c) != null) {
                tw4Var.a(Integer.valueOf(k20Var.e), Integer.valueOf(k20Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public hc2 getCell() {
        g77 g77Var = this.w0;
        if (g77Var == null) {
            return null;
        }
        for (int i = 0; i < g77Var.getChildCount(); i++) {
            if (g77Var.getChildAt(i) instanceof hc2) {
                return (hc2) g77Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // p54
    public final o54 a() {
        return new k77(this, getContext());
    }

    @Override // p54
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // p54
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new pa9();
        }
        float scaleX = viewGroup.getScaleX();
        return new pa9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - pm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - pm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + pm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + pm.M(71.0f));
    }

    @Override // p54
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (((z77) r0.get(0)).U == na2.b) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        f77 f77Var = this.v0;
        f77Var.measure(i, i2);
        setMeasuredDimension(f77Var.getMeasuredWidth(), f77Var.getMeasuredHeight());
        k();
        if (this.F0) {
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - pm.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - pm.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * pm.M(19.0f);
            }
            setPosition(position);
            this.F0 = false;
        }
    }

    public final float r(RectF rectF) {
        bya byaVar;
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
            g77 g77Var = this.w0;
            if (i >= g77Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return pm.M(oia.U0);
            }
            View childAt = g77Var.getChildAt(i);
            boolean z = childAt instanceof hc2;
            f77 f77Var = this.v0;
            if (z) {
                hc2 hc2Var = (hc2) childAt;
                if (hc2Var.getMessageObject() == null || !hc2Var.getMessageObject().u4() || hc2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + f77Var.getX() + hc2Var.getBackgroundDrawableLeft() + pm.M(1.0f);
                    if (this.y0 == null) {
                        x += pm.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + f77Var.getX()) + hc2Var.getBackgroundDrawableRight()) - pm.M(1.66f);
                    float M = pm.M(2.0f) + childAt.getY() + f77Var.getY() + hc2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + f77Var.getY()) + hc2Var.getBackgroundDrawableBottom()) - pm.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = hc2Var.getX() + f77Var.getX() + hc2Var.getPhotoImage().O0;
                    f2 = hc2Var.getPhotoImage().v() + hc2Var.getX() + f77Var.getX();
                    f3 = hc2Var.getY() + f77Var.getY() + hc2Var.getPhotoImage().P0;
                    y = hc2Var.getPhotoImage().w() + hc2Var.getY() + f77Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof wl1) {
                wl1 wl1Var = (wl1) childAt;
                if (wl1Var instanceof hf2) {
                    hf2 hf2Var = (hf2) wl1Var;
                    if (hf2Var.B0 != null && (byaVar = hf2Var.H0) != null && byaVar.Q != null) {
                        float x3 = wl1Var.getX() + f77Var.getX() + wl1Var.getBoundsLeft();
                        float x4 = wl1Var.getX() + f77Var.getX() + wl1Var.getBoundsRight();
                        float y2 = wl1Var.getY() + f77Var.getY();
                        float y3 = wl1Var.getY() + f77Var.getY() + wl1Var.getMeasuredHeight();
                        f4 = Math.min(Math.min(f4, x3), x4);
                        f7 = Math.max(Math.max(f7, x3), x4);
                        f6 = Math.min(Math.min(f6, y2), y3);
                        f5 = Math.max(Math.max(f5, y2), y3);
                    }
                }
            }
            i++;
        }
    }

    public final void s() {
        g77 g77Var = this.w0;
        g77Var.invalidate();
        for (int i = 0; i < g77Var.getChildCount(); i++) {
            g77Var.getChildAt(i).invalidate();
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
    public void setupTheme(bbb bbbVar) {
        SparseIntArray T0;
        int[] iArr;
        int i;
        yue i2;
        if (bbbVar == null) {
            this.H0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ave.Q0(string) == null || ave.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        zue zueVar = ave.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = bbbVar.y0;
            this.G0 = z;
            zue Q0 = !z ? ave.Q0(str2) : ave.Q0(str);
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? ave.T0(null, str3, strArr) : ave.T0(new File(Q0.b), null, strArr);
            this.H0.clear();
            iArr = ave.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.H0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.H0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.H0);
            }
            s();
        }
        str = string;
        boolean z2 = bbbVar.y0;
        this.G0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        this.H0.clear();
        iArr = ave.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
