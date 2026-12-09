// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class hj1 extends e implements zu7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public ia9 L;
    public t7 M;
    public hf9 N;
    public ui1 O;
    public FrameLayout P;
    public l61 Q;
    public qi1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public ri1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public iwb r0;
    public int s;
    public final SparseIntArray s0;
    public final n97 t0;
    public final n97 u0;
    public final n97 v0;
    public long w;
    public final n97 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public hj1(long j) {
        super(null);
        boolean o = nwb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(nwb.w0(nwb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.y0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        xi7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 15));
        this.resourceProvider = new gj1(this);
        this.t0 = new n97(0, false, false, this.resourceProvider);
        this.u0 = new n97(0, false, true, this.resourceProvider);
        this.v0 = new n97(0, true, false, this.resourceProvider);
        this.w0 = new n97(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof vi1) {
            ((vi1) view).updateColors();
            return;
        }
        if (view instanceof gtb) {
            ((gtb) view).updateColors();
        } else if (view instanceof yi1) {
            ((yi1) view).updateColors();
        } else if (view instanceof fj1) {
            ((fj1) view).updateColors();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.Q.R) {
            return;
        }
        int i3 = this.b;
        int Z0 = Z0();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < Z0) {
            this.Q.setLoading(true);
            getMessagesController().G0().b(j2, this.c, new li1(this, b4));
            return;
        }
        int[] iArr = {0};
        final tv0 tv0Var = new tv0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
        if (M0 == null) {
            mf4.d("channel is null in ChannelColorAcitivity");
            lu2.u(null, 2131743467, m41.b0(this), R.raw.error, 36);
            return;
        }
        this.Q.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    TLRPC.TL_channels_updateColor tL_channels_updateColor = new TLRPC.TL_channels_updateColor();
                    tL_channels_updateColor.channel = getMessagesController().h1(j3);
                    tL_channels_updateColor.for_profile = z;
                    peerColor = M0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        M0.profile_color = peerColor;
                        M0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        tL_channels_updateColor.flags |= 4;
                        tL_channels_updateColor.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        tL_channels_updateColor.flags |= 1;
                        tL_channels_updateColor.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(tL_channels_updateColor, new RequestDelegate(this) { // from class: ji1
                        public final /* synthetic */ hj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            tv0 tv0Var2 = tv0Var;
                            hj1 hj1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!zg2.t(this.F, this.G)) {
                    TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
                    tL_messages_setChatWallPaper.peer = getMessagesController().j1(j2);
                    TLRPC.WallPaper wallPaper = this.G;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(zg2.h(wallPaper));
                        int i4 = tL_messages_setChatWallPaper.flags | 1;
                        if (isEmpty) {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.G;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.G;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.G.id;
                                tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            tL_messages_setChatWallPaper.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            tL_messages_setChatWallPaper.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            tL_messages_setChatWallPaper.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            tL_messages_setChatWallPaper.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = zg2.h(this.G);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new RequestDelegate(this) { // from class: ji1
                        public final /* synthetic */ hj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            tv0 tv0Var2 = tv0Var;
                            hj1 hj1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull N0 = getMessagesController().N0(j3);
                    zg2.e(this.currentAccount).p(j2, this.G);
                    if (N0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.G;
                        int i5 = N0.flags2;
                        if (wallPaper4 == null) {
                            N0.flags2 = i5 & (-129);
                            N0.wallpaper = null;
                        } else {
                            N0.flags2 = i5 | 128;
                            N0.wallpaper = wallPaper4;
                        }
                        getMessagesController().c4(N0);
                        dv7 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(dv7.V, N0, 0, bool, bool);
                    }
                }
                if (gi3.a(this.y, this.E)) {
                    TLRPC.TL_channels_updateEmojiStatus tL_channels_updateEmojiStatus = new TLRPC.TL_channels_updateEmojiStatus();
                    tL_channels_updateEmojiStatus.channel = getMessagesController().h1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.E;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        tL_channels_updateEmojiStatus.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        M0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        tL_channels_updateEmojiStatus.emoji_status = tL_inputEmojiStatusCollectible;
                        M0.emoji_status = this.E;
                        M0.flags |= 512;
                    } else {
                        tL_channels_updateEmojiStatus.emoji_status = emojiStatus;
                        M0.emoji_status = emojiStatus;
                        M0.flags |= 512;
                    }
                    getMessagesController().y5(j2, this.E);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(tL_channels_updateEmojiStatus, new RequestDelegate(this) { // from class: ji1
                        public final /* synthetic */ hj1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            tv0 tv0Var2 = tv0Var;
                            hj1 hj1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    } else {
                                        hj1Var.getClass();
                                    }
                                    tv0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.Q.setLoading(r13);
                    return;
                }
                getMessagesController().b4(M0, r13);
                dv7 notificationCenter2 = getNotificationCenter();
                int i6 = xi7.w5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor2 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor2.channel = getMessagesController().h1(j3);
        tL_channels_updateColor2.for_profile = false;
        TLRPC.PeerColor peerColor2 = M0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            M0.color = peerColor2;
            M0.flags2 |= 128;
        }
        int i7 = tL_channels_updateColor2.flags;
        b2 = b;
        tL_channels_updateColor2.flags = i7 | 4;
        int i8 = this.f;
        tL_channels_updateColor2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            tL_channels_updateColor2.flags = i7 | 5;
            tL_channels_updateColor2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(tL_channels_updateColor2, new RequestDelegate(this) { // from class: ji1
            public final /* synthetic */ hj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                tv0 tv0Var2 = tv0Var;
                hj1 hj1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        TLRPC.TL_channels_updateColor tL_channels_updateColor3 = new TLRPC.TL_channels_updateColor();
        tL_channels_updateColor3.channel = getMessagesController().h1(j3);
        tL_channels_updateColor3.for_profile = z;
        peerColor = M0.profile_color;
        if (peerColor == null) {
        }
        i = this.s;
        if (i < 0) {
        }
        j = this.x;
        if (j == 0) {
        }
        iArr[b3] = iArr[b3] + 1;
        final byte b52 = b2;
        getConnectionsManager().sendRequest(tL_channels_updateColor3, new RequestDelegate(this) { // from class: ji1
            public final /* synthetic */ hj1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                tv0 tv0Var2 = tv0Var;
                hj1 hj1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            hj1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                        } else {
                            hj1Var.getClass();
                        }
                        tv0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!zg2.t(this.F, this.G)) {
        }
        if (gi3.a(this.y, this.E)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void B0() {
        hf9 hf9Var = new hf9(getParentActivity(), this.resourceProvider);
        this.N = hf9Var;
        hf9Var.setSections(false);
    }

    public final View C0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int D0() {
        return getMessagesController().n4.r2.f();
    }

    public int E0() {
        return 0;
    }

    public int F0() {
        return 0;
    }

    public final TLRPC.Document G0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int I0() {
        return 2131752377;
    }

    public int J0() {
        return getMessagesController().n4.i2.f();
    }

    public int K0() {
        return 2131752378;
    }

    public int L0() {
        return 0;
    }

    public int M0() {
        return 3;
    }

    public int N0() {
        return getMessagesController().n4.h2.f();
    }

    public int O0() {
        return 2131752283;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 2131752221;
    }

    public int S0() {
        return getMessagesController().n4.q2.f();
    }

    public int T0() {
        return 2131752222;
    }

    public final boolean U0() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && gi3.a(this.y, this.E) && zg2.t(this.F, this.G)) ? false : true;
    }

    public boolean V0() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof vi1)) {
            if (i == this.f0) {
                this.s = -1;
                this.x = 0L;
                if (this.E instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.E = null;
                }
                i1();
                e1(true);
                j1();
                g1(true);
                return;
            }
            if (i == this.Y) {
                Activity parentActivity = getParentActivity();
                iwb iwbVar = this.resourceProvider;
                li1 li1Var = new li1(this, b);
                xu9 xu9Var = new xu9((Object) this, (byte) 13);
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
                int i2 = ng2.b2;
                f32 f32Var = new f32(parentActivity, this, false, false, false, iwbVar);
                f32Var.Y0(kh6.M0(2131752097, null));
                f32Var.d3 = new eg2(f32Var, tL_premium_boostsStatus, iwbVar, xu9Var, this.a, li1Var, this);
                f32Var.X0(1, false);
                f32Var.v0();
                f32Var.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                f32Var.show();
                return;
            }
            return;
        }
        int i3 = this.k0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                aj5 aj5Var = new aj5(-j2);
                aj5Var.j0(chatFull);
                presentFragment(aj5Var);
                return;
            }
            return;
        }
        if (i == this.V) {
            f = this.n;
        } else if (i == this.d0) {
            f = this.x;
        } else {
            if (i != this.g0) {
                j = 0;
                if (i != this.i0) {
                    int L0 = L0();
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.c;
                    if (tL_premium_boostsStatus2 != null && tL_premium_boostsStatus2.level < L0) {
                        a1(29);
                        return;
                    }
                    aj5 aj5Var2 = new aj5(-j2, 0);
                    aj5Var2.j0(chatFull);
                    presentFragment(aj5Var2);
                    return;
                }
                vi1 vi1Var = (vi1) view;
                boolean z = i == this.g0;
                ki1 ki1Var = new ki1(this, i, view);
                int w0 = this.E instanceof TLRPC.TL_emojiStatusCollectible ? nwb.w0(nwb.v6, this.resourceProvider) : vi1Var.f;
                if (this.R == null) {
                    om omVar = vi1Var.c;
                    c9a[] c9aVarArr = new c9a[1];
                    boolean z2 = ((float) (vi1Var.getHeight() + vi1Var.getTop())) > ((float) this.N.getMeasuredHeight()) / 2.0f;
                    float M = bm.M(330.0f);
                    Point point = bm.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(bm.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = omVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof qm) {
                            ((qm) drawable).n(omVar);
                        }
                        drawableArr[1] = null;
                    }
                    omVar.f();
                    vi1Var.f();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    int M2 = z2 ? (bm.M(12.0f) + (-rect.centerY())) - min : (-(vi1Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    pi1 pi1Var = new pi1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, w0, ki1Var, c9aVarArr);
                    pi1Var.h1 = true;
                    pi1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    pi1Var.setSaveState(3);
                    pi1Var.y(omVar, vi1Var);
                    qi1 qi1Var = new qi1(this, pi1Var);
                    this.R = qi1Var;
                    c9aVarArr[0] = qi1Var;
                    qi1Var.showAsDropDown(vi1Var, 0, M2, 53);
                    c9aVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.E;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : gi3.f(emojiStatus);
        }
        j = f;
        if (i != this.i0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(hi1 hi1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            oi7 oi7Var = getMessagesController().H3;
            ni7 d = oi7Var == null ? null : oi7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                byte b = 24;
                if (this.r != this.s) {
                    oi7 oi7Var2 = getMessagesController().I3;
                    ni7 d2 = oi7Var2 != null ? oi7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().n4.g2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && N0() > this.b) {
                            i2 = 28;
                        }
                        if (!gi3.a(this.y, this.E) && J0() > this.b) {
                            i2 = !(this.E instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!zg2.t(this.F, this.G)) {
                            i2 = !TextUtils.isEmpty(zg2.h(this.G)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        oi1 oi1Var = new oi1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        oi1Var.m1(hi1Var);
                        oi1Var.l1(this.c, true);
                        long j = this.a;
                        oi1Var.n1(j);
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                        if (M0 != null) {
                            oi1Var.H2 = new i41(this, M0, b);
                        }
                        showDialog(oi1Var);
                        this.Q.setLoading(false);
                        return;
                    }
                }
                i2 = 20;
                int i32 = i;
                if (this.h != this.n) {
                    i2 = 27;
                }
                if (this.w != this.x) {
                    i2 = 28;
                }
                if (!gi3.a(this.y, this.E)) {
                    if (!(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!zg2.t(this.F, this.G)) {
                }
                int i42 = i2;
                if (getParentActivity() == null) {
                    return;
                } else {
                    return;
                }
            }
        }
        i = 0;
        byte b2 = 24;
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        if (!gi3.a(this.y, this.E)) {
        }
        if (!zg2.t(this.F, this.G)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void Y0() {
        iwb iwbVar = this.resourceProvider;
        if (iwbVar instanceof gj1) {
            hj1 hj1Var = ((gj1) iwbVar).a;
            hj1Var.K = !hj1Var.K;
            hj1Var.k1();
            hj1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        nwb.Cm++;
    }

    public final int Z0() {
        int i = 0;
        if (this.e != this.f) {
            oi7 oi7Var = getMessagesController().H3;
            ni7 d = oi7Var == null ? null : oi7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.g2.f());
        }
        if (this.r != this.s) {
            oi7 oi7Var2 = getMessagesController().I3;
            ni7 d2 = oi7Var2 != null ? oi7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!gi3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        return !zg2.t(this.F, this.G) ? Math.max(i, S0()) : i;
    }

    public final void b1(boolean z, boolean z2) {
        if (this.q0 != z) {
            this.q0 = z;
            if (z2) {
                ia9 ia9Var = this.L;
                ia9Var.L(z ? ia9Var.e[0] : 0);
                ia9 ia9Var2 = this.L;
                if (ia9Var2 != null) {
                    ia9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.L.e[0] - 1 : 0;
            this.L.J(i, false, true);
            this.L.L(i);
            t7 t7Var = this.M;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void c1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = kh6.M0(2131752393, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752392, null);
        alertDialog$Builder.g(kh6.M0(2131751327, null), new vd(this) { // from class: ni1
            public final /* synthetic */ hj1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void m(de deVar2, int i) {
                byte b2 = b;
                hj1 hj1Var = this.b;
                switch (b2) {
                    case 0:
                        hj1Var.finishFragment();
                        break;
                    default:
                        hj1Var.A0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(kh6.M0(2131754201, null), new vd(this) { // from class: ni1
            public final /* synthetic */ hj1 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void m(de deVar2, int i) {
                byte b22 = b2;
                hj1 hj1Var = this.b;
                switch (b22) {
                    case 0:
                        hj1Var.finishFragment();
                        break;
                    default:
                        hj1Var.A0();
                        break;
                }
            }
        });
        showDialog(deVar);
        lxb.X((TextView) deVar.d(-2), nwb.q7, getResourceProvider());
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 d;
        xi7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = we2.F(M0);
            this.f = F;
            this.e = F;
            long G = we2.G(M0);
            this.n = G;
            this.h = G;
            int I = we2.I(M0);
            this.s = I;
            this.r = I;
            long J = we2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = zg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        t8 t8Var = new t8(this, (byte) 21);
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(kh6.M0(2131752394, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(t8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(kh6.M0(2131752394, null));
            this.actionBar.setActionBarMenuOnItemClick(t8Var);
        }
        ia9 ia9Var = new ia9(R.raw.sun_outline, bm.M(28.0f), bm.M(28.0f), true, null);
        this.L = ia9Var;
        ia9Var.h = true;
        if (this.K) {
            ia9Var.I(35);
            this.L.L(36);
        } else {
            ia9Var.L(0);
            this.L.I(0);
        }
        this.L.a0 = true;
        int w0 = nwb.w0(nwb.J9, this.resourceProvider);
        this.L.M(w0, "Sunny");
        this.L.M(w0, "Path 6");
        this.L.M(w0, "Path");
        this.L.M(w0, "Path 5");
        xta xtaVar2 = this.simpleActionBar;
        if (xtaVar2 != null) {
            dua E = xtaVar2.E();
            ia9 ia9Var2 = this.L;
            E.getClass();
            d = E.b(1, 0, null, ia9Var2, bm.M(48.0f), null);
        } else {
            d = this.actionBar.x().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        j1();
        B0();
        if (this.d) {
            this.N.setBackgroundColor(getThemedColor(nwb.a7));
        } else {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        }
        hf9 hf9Var = this.N;
        ui1 ui1Var = new ui1(this);
        this.O = ui1Var;
        hf9Var.setAdapter(ui1Var);
        new gb5(3);
        this.N.setLayoutManager(new ra6());
        frameLayout.addView(this.N, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        byte b = 5;
        this.N.setOnItemClickListener(new l0(this, N0, b));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.N.setItemAnimator(je3Var);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.Q = l61Var;
        l61Var.i(kh6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new u81(this, (byte) 8));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            lxb.h(nwb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, k1f.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, k1f.e(-1, 68, 80));
        setBulletinDelegate(new ez(this, b));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            ui1 ui1Var = this.O;
            if (ui1Var != null) {
                ui1Var.f();
            }
            e1(true);
        }
    }

    @Override // zu7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.s3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                d1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == dv7.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().G0().a(j, new li1(this, b));
        } else if (i == dv7.A1 && j == ((Long) objArr[0]).longValue()) {
            jq5 jq5Var = this.parentLayout;
            if (jq5Var == null || jq5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    public void e1(boolean z) {
        if (this.Q == null || this.c == null) {
            return;
        }
        int Z0 = Z0();
        if (this.b >= Z0) {
            this.Q.g(null, z);
            return;
        }
        if (this.J == null) {
            this.J = new SpannableStringBuilder("l");
            wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
            wo2Var.n = 1;
            this.J.setSpan(wo2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) kh6.G(Z0, "BoostLevelRequired", new Object[0]));
        this.Q.g(spannableStringBuilder, z);
    }

    public void g1(boolean z) {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(nwb.A8) : -1);
            this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(nwb.v8) : -1, false);
            this.actionBar.K(getThemedColor(nwb.t8), false);
        }
        if (z) {
            return;
        }
        this.O.f();
        bm.e0(this.N, new jn0(this));
        if (this.d) {
            this.P.setBackgroundColor(getThemedColor(nwb.a7));
        }
        this.Q.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.N;
    }

    public final void h1(boolean z) {
        pa7 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof gzb) {
            gzb gzbVar = (gzb) C0;
            vd2[] cells = gzbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                vd2 vd2Var = cells[i];
                if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = pu8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            gzbVar.setOverrideBackground(e);
        }
        if (C02 instanceof xb8) {
            ((xb8) C02).a(this.f, z);
        } else if (C02 instanceof yi1) {
            ((yi1) C02).a(this.f, z);
        }
        if (C03 instanceof vi1) {
            vi1 vi1Var = (vi1) C03;
            vi1Var.a(this.currentAccount, this.f, true);
            vi1Var.c(this.n, false, z);
        }
        if (C04 instanceof fj1) {
            fj1 fj1Var = (fj1) C04;
            String h = zg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            fj1Var.a(h, z);
            fj1Var.setGalleryWallpaper(this.H);
        }
    }

    public final void i1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View C0 = C0(this.a0);
        View C02 = C0(this.c0);
        View C03 = C0(this.d0);
        View C04 = C0(this.g0);
        View C05 = C0(this.i0);
        View C06 = C0(this.k0);
        if (C0 instanceof aj1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                aj1 aj1Var = (aj1) C0;
                zi1 zi1Var = aj1Var.b;
                ni7 a = ni7.a(emojiStatus);
                zi1Var.c(a, true);
                aj1Var.a.c(a, true);
                zi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                aj1 aj1Var2 = (aj1) C0;
                zi1 zi1Var2 = aj1Var2.b;
                int i = this.s;
                zi1Var2.b(i, true);
                aj1Var2.a.b(aj1Var2.h.currentAccount, i, true);
                zi1Var2.d(this.x, false, true);
            }
            aj1 aj1Var3 = (aj1) C0;
            zi1 zi1Var3 = aj1Var3.b;
            zi1Var3.e(gi3.f(this.E), false, true);
            zi1Var3.a(this.f);
            aj1Var3.updateColors();
        }
        if (C02 instanceof xb8) {
            ((xb8) C02).a(this.s, true);
        } else if (C02 instanceof yi1) {
            ((yi1) C02).a(this.f, true);
        }
        if (C03 instanceof vi1) {
            vi1 vi1Var = (vi1) C03;
            vi1Var.a(this.currentAccount, this.s, false);
            vi1Var.c(this.x, false, true);
        }
        if (C04 instanceof vi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((vi1) C04).b(ni7.a(emojiStatus2));
            } else {
                ((vi1) C04).a(this.currentAccount, this.s, false);
            }
            ((vi1) C04).c(gi3.f(this.E), gi3.A(this.E), true);
        }
        boolean z = C05 instanceof vi1;
        long j = this.a;
        if (z) {
            vi1 vi1Var2 = (vi1) C05;
            vi1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 == null || (stickerSet2 = N0.emojiset) == null) {
                vi1Var2.c(0L, false, false);
            } else {
                vi1Var2.c(H0(stickerSet2), false, false);
            }
        }
        if (C06 instanceof vi1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 == null || (stickerSet = N02.stickerset) == null) {
                ((vi1) C06).c(0L, false, false);
            } else {
                ((vi1) C06).d(G0(stickerSet));
            }
        }
        j1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !U0() || this.b < Z0();
    }

    public void j1() {
        ui1 ui1Var;
        ui1 ui1Var2;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.f0 >= 0;
            this.S = 11;
            this.f0 = 10;
            if (!z && (ui1Var = this.O) != null) {
                ui1Var.i(10);
                this.O.g(this.d0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ui1Var2 = this.O) != null) {
                ui1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[LOOP:1: B:32:0x009a->B:34:0x00a0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1() {
        SparseIntArray S0;
        int[] iArr;
        int i;
        lwb i2;
        View C0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (nwb.P0(string) == null || nwb.P0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (nwb.P0(string2) == null || !nwb.P0(string2).o()) {
            string2 = "Dark Blue";
        }
        mwb mwbVar = nwb.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (mwbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            mwb P0 = !this.K ? nwb.P0(str2) : nwb.P0(str);
            this.s0.clear();
            String[] strArr = new String[1];
            String str3 = P0.d;
            S0 = str3 == null ? nwb.S0(null, str3, strArr) : nwb.S0(new File(P0.b), null, strArr);
            iArr = nwb.fm;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.s0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < S0.size(); i++) {
                this.s0.put(S0.keyAt(i), S0.valueAt(i));
            }
            i2 = P0.i(false);
            if (i2 != null) {
                i2.d(S0, this.s0);
            }
            this.z0.setColor(nwb.w0(nwb.d7, this.resourceProvider));
            this.I = pu8.e(this.I, this.currentAccount, this.G, this.K);
            C0 = C0(this.T);
            if (C0 instanceof gzb) {
                return;
            }
            ((gzb) C0).setOverrideBackground(this.I);
            return;
        }
        str = string;
        if (!this.K) {
        }
        this.s0.clear();
        String[] strArr2 = new String[1];
        String str32 = P0.d;
        if (str32 == null) {
        }
        iArr = nwb.fm;
        if (iArr != null) {
        }
        while (i < S0.size()) {
        }
        i2 = P0.i(false);
        if (i2 != null) {
        }
        this.z0.setColor(nwb.w0(nwb.d7, this.resourceProvider));
        this.I = pu8.e(this.I, this.currentAccount, this.G, this.K);
        C0 = C0(this.T);
        if (C0 instanceof gzb) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < Z0() || !U0()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        c1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, dv7.Y2);
        getNotificationCenter().b(this, dv7.s3);
        getNotificationCenter().b(this, dv7.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.Y2);
        getNotificationCenter().n(this, dv7.s3);
        getNotificationCenter().n(this, dv7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.P == null) {
            return;
        }
        int M = bm.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.P.setLayoutParams(layoutParams);
        }
        if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
            this.P.setPadding(i, 0, i3, i4);
        }
        nh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), bm.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        yv5 yv5Var = this.mSystemInsets;
        onInsets(yv5Var.a, yv5Var.b, yv5Var.c, yv5Var.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(iwb iwbVar) {
        this.r0 = iwbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void y0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(nwb.A8) : -1);
        this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(nwb.v8) : -1, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(nwb.s8));
        }
        hf9 hf9Var = this.N;
        if (hf9Var != null && this.d) {
            hf9Var.setBackgroundColor(getThemedColor(nwb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(nwb.a7));
        }
    }

    public void a1(int i) {
    }
}
