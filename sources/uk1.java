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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class uk1 extends e implements a38 {
    public final Drawable A0;
    public final Drawable B0;
    public final Paint C0;
    public TLRPC.EmojiStatus H;
    public TLRPC.WallPaper I;
    public TLRPC.WallPaper J;
    public TLRPC.WallPaper K;
    public Drawable L;
    public SpannableStringBuilder M;
    public boolean N;
    public qj9 O;
    public t7 P;
    public oo9 Q;
    public hk1 R;
    public FrameLayout S;
    public z71 T;
    public dk1 U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public int b0;
    public opc c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public boolean e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public long n;
    public int n0;
    public int o0;
    public e p0;
    public ek1 q0;
    public int r;
    public float r0;
    public int s;
    public ValueAnimator s0;
    public boolean t0;
    public krd u0;
    public final SparseIntArray v0;
    public long w;
    public final vg7 w0;
    public long x;
    public final vg7 x0;
    public TLRPC.EmojiStatus y;
    public final vg7 y0;
    public final vg7 z0;

    public uk1(long j) {
        super(null);
        boolean o = ord.I.o();
        this.N = o;
        this.V = 0;
        this.t0 = o;
        this.v0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.C0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(ord.u0(ord.X6, this.resourceProvider));
        this.A0 = a.b.getDrawable(R.drawable.msg_check_s).mutate();
        this.B0 = a.b.getDrawable(R.drawable.msg_halfcheck).mutate();
        this.a = j;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
        if (O0 != null) {
            this.b = O0.level;
        }
        kq7.w1(this.currentAccount).I0().a(j, new x0(this, O0, (byte) 16));
        this.resourceProvider = new tk1(this);
        this.w0 = new vg7(0, false, false, this.resourceProvider);
        this.x0 = new vg7(0, false, true, this.resourceProvider);
        this.y0 = new vg7(0, true, false, this.resourceProvider);
        this.z0 = new vg7(0, true, true, this.resourceProvider);
    }

    public static void n1(View view) {
        if (view instanceof ik1) {
            ((ik1) view).updateColors();
            return;
        }
        if (view instanceof hod) {
            ((hod) view).updateColors();
        } else if (view instanceof lk1) {
            ((lk1) view).updateColors();
        } else if (view instanceof sk1) {
            ((sk1) view).updateColors();
        }
    }

    public final void G0() {
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        aVar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(ord.u8) : -1);
        this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(ord.p8) : -1, false);
    }

    public void H0() {
        G0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(ord.m8));
        }
        oo9 oo9Var = this.Q;
        if (oo9Var != null && this.d) {
            oo9Var.setBackgroundColor(getThemedColor(ord.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(ord.U6));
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
    public final void I0() {
        byte b;
        byte b2;
        byte b3;
        boolean z;
        TLRPC.PeerColor peerColor;
        int i;
        int i2;
        long j;
        ?? r13;
        if (this.c == null || this.T.U) {
            return;
        }
        int i3 = this.b;
        int h1 = h1();
        long j2 = this.a;
        byte b4 = 1;
        if (i3 < h1) {
            this.T.setLoading(true);
            getMessagesController().I0().b(j2, this.c, new yj1(this, b4));
            return;
        }
        int[] iArr = {0};
        final bx0 bx0Var = new bx0((Object) this, (Object) new boolean[]{false}, (Object) new int[]{0}, (Object) iArr, (byte) 2);
        long j3 = -j2;
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j3));
        if (O0 == null) {
            mk4.d("channel is null in ChannelColorAcitivity");
            sw2.v(null, 2131743328, x51.b0(this), R.raw.error, 36);
            return;
        }
        this.T.setLoading(true);
        if (this.e == this.f) {
            b = 3;
            if (this.h == this.n) {
                b2 = 3;
                z = true;
                b3 = 0;
                if (this.r == this.s || this.w != this.x) {
                    yzc yzcVar = new yzc();
                    yzcVar.channel = getMessagesController().j1(j3);
                    yzcVar.for_profile = z;
                    peerColor = O0.profile_color;
                    if (peerColor == null) {
                        peerColor = new TLRPC.TL_peerColor();
                        O0.profile_color = peerColor;
                        O0.flags2 |= 256;
                    }
                    i = this.s;
                    if (i < 0) {
                        yzcVar.flags |= 4;
                        yzcVar.color = i;
                        i2 = peerColor.flags | 1;
                        peerColor.flags = i2;
                        peerColor.color = i;
                    } else {
                        i2 = peerColor.flags & (-2);
                        peerColor.flags = i2;
                    }
                    j = this.x;
                    if (j == 0) {
                        yzcVar.flags |= 1;
                        yzcVar.background_emoji_id = j;
                        peerColor.flags = i2 | 2;
                        peerColor.background_emoji_id = j;
                    } else {
                        peerColor.flags = i2 & (-3);
                        peerColor.background_emoji_id = 0L;
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b5 = b2;
                    getConnectionsManager().sendRequest(yzcVar, new RequestDelegate(this) { // from class: wj1
                        public final /* synthetic */ uk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b6 = b5;
                            bx0 bx0Var2 = bx0Var;
                            uk1 uk1Var = this.b;
                            switch (b6) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                }
                if (!fj2.t(this.I, this.J)) {
                    kbd kbdVar = new kbd();
                    kbdVar.peer = getMessagesController().n1(j2);
                    TLRPC.WallPaper wallPaper = this.J;
                    if (wallPaper != null) {
                        boolean isEmpty = TextUtils.isEmpty(fj2.h(wallPaper));
                        int i4 = kbdVar.flags | 1;
                        if (isEmpty) {
                            kbdVar.flags = i4;
                            TLRPC.WallPaper wallPaper2 = this.J;
                            if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                                TLRPC.WallPaper wallPaper3 = this.J;
                                tL_inputWallPaper.id = wallPaper3.id;
                                tL_inputWallPaper.access_hash = wallPaper3.access_hash;
                                kbdVar.wallpaper = tL_inputWallPaper;
                            } else if (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile) {
                                TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                                tL_inputWallPaperNoFile.id = this.J.id;
                                kbdVar.wallpaper = tL_inputWallPaperNoFile;
                            }
                        } else {
                            kbdVar.flags = i4;
                            TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile2 = new TLRPC.TL_inputWallPaperNoFile();
                            kbdVar.wallpaper = tL_inputWallPaperNoFile2;
                            tL_inputWallPaperNoFile2.id = 0L;
                            kbdVar.flags |= 4;
                            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
                            kbdVar.settings = tL_wallPaperSettings;
                            tL_wallPaperSettings.flags |= 128;
                            tL_wallPaperSettings.emoticon = fj2.h(this.J);
                        }
                    }
                    iArr[b3] = iArr[b3] + 1;
                    final byte b6 = b3;
                    getConnectionsManager().sendRequest(kbdVar, new RequestDelegate(this) { // from class: wj1
                        public final /* synthetic */ uk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b6;
                            bx0 bx0Var2 = bx0Var;
                            uk1 uk1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                    TLRPC.ChatFull P0 = getMessagesController().P0(j3);
                    fj2.e(this.currentAccount).p(j2, this.J);
                    if (P0 != null) {
                        TLRPC.WallPaper wallPaper4 = this.J;
                        int i5 = P0.flags2;
                        if (wallPaper4 == null) {
                            P0.flags2 = i5 & (-129);
                            P0.wallpaper = null;
                        } else {
                            P0.flags2 = i5 | 128;
                            P0.wallpaper = wallPaper4;
                        }
                        getMessagesController().i4(P0);
                        e38 notificationCenter = getNotificationCenter();
                        Boolean bool = Boolean.FALSE;
                        notificationCenter.k(e38.V, P0, 0, bool, bool);
                    }
                }
                if (dm3.a(this.y, this.H)) {
                    zzc zzcVar = new zzc();
                    zzcVar.channel = getMessagesController().j1(j3);
                    TLRPC.EmojiStatus emojiStatus = this.H;
                    if (emojiStatus == null || (emojiStatus instanceof TLRPC.TL_emojiStatusEmpty)) {
                        zzcVar.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.emoji_status = new TLRPC.TL_emojiStatusEmpty();
                        O0.flags2 &= -513;
                    } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                        TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
                        tL_inputEmojiStatusCollectible.collectible_id = tL_emojiStatusCollectible.collectible_id;
                        tL_inputEmojiStatusCollectible.flags = tL_emojiStatusCollectible.flags;
                        tL_inputEmojiStatusCollectible.until = tL_emojiStatusCollectible.until;
                        zzcVar.emoji_status = tL_inputEmojiStatusCollectible;
                        O0.emoji_status = this.H;
                        O0.flags |= 512;
                    } else {
                        zzcVar.emoji_status = emojiStatus;
                        O0.emoji_status = emojiStatus;
                        O0.flags |= 512;
                    }
                    getMessagesController().E5(j2, this.H);
                    r13 = 0;
                    final byte b7 = 1;
                    iArr[0] = iArr[0] + 1;
                    getConnectionsManager().sendRequest(zzcVar, new RequestDelegate(this) { // from class: wj1
                        public final /* synthetic */ uk1 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b62 = b7;
                            bx0 bx0Var2 = bx0Var;
                            uk1 uk1Var = this.b;
                            switch (b62) {
                                case 0:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 1:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                case 2:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                                default:
                                    if (tLObject instanceof TLRPC.Updates) {
                                        uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                                    } else {
                                        uk1Var.getClass();
                                    }
                                    bx0Var2.a(tL_error);
                                    break;
                            }
                        }
                    });
                } else {
                    r13 = 0;
                }
                if (iArr[r13] != 0) {
                    finishFragment();
                    this.T.setLoading(r13);
                    return;
                }
                getMessagesController().h4(O0, r13);
                e38 notificationCenter2 = getNotificationCenter();
                int i6 = kq7.A5;
                Object[] objArr = new Object[1];
                objArr[r13] = Integer.valueOf(TLObject.FLAG_19);
                notificationCenter2.k(2, objArr);
                return;
            }
        } else {
            b = 3;
        }
        yzc yzcVar2 = new yzc();
        yzcVar2.channel = getMessagesController().j1(j3);
        yzcVar2.for_profile = false;
        TLRPC.PeerColor peerColor2 = O0.color;
        if (peerColor2 == null) {
            peerColor2 = new TLRPC.TL_peerColor();
            O0.color = peerColor2;
            O0.flags2 |= 128;
        }
        int i7 = yzcVar2.flags;
        b2 = b;
        yzcVar2.flags = i7 | 4;
        int i8 = this.f;
        yzcVar2.color = i8;
        int i9 = peerColor2.flags;
        b3 = 0;
        int i10 = i9 | 1;
        peerColor2.flags = i10;
        peerColor2.color = i8;
        z = true;
        long j4 = this.n;
        if (j4 != 0) {
            yzcVar2.flags = i7 | 5;
            yzcVar2.background_emoji_id = j4;
            peerColor2.flags = i9 | 3;
            peerColor2.background_emoji_id = j4;
        } else {
            peerColor2.flags = i10 & (-3);
            peerColor2.background_emoji_id = 0L;
        }
        iArr[0] = iArr[0] + 1;
        final byte b8 = 2;
        getConnectionsManager().sendRequest(yzcVar2, new RequestDelegate(this) { // from class: wj1
            public final /* synthetic */ uk1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b8;
                bx0 bx0Var2 = bx0Var;
                uk1 uk1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (this.r == this.s) {
        }
        yzc yzcVar3 = new yzc();
        yzcVar3.channel = getMessagesController().j1(j3);
        yzcVar3.for_profile = z;
        peerColor = O0.profile_color;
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
        getConnectionsManager().sendRequest(yzcVar3, new RequestDelegate(this) { // from class: wj1
            public final /* synthetic */ uk1 b;

            {
                this.b = this;
            }

            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b62 = b52;
                bx0 bx0Var2 = bx0Var;
                uk1 uk1Var = this.b;
                switch (b62) {
                    case 0:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    case 1:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    case 2:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                    default:
                        if (tLObject instanceof TLRPC.Updates) {
                            uk1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                        } else {
                            uk1Var.getClass();
                        }
                        bx0Var2.a(tL_error);
                        break;
                }
            }
        });
        if (!fj2.t(this.I, this.J)) {
        }
        if (dm3.a(this.y, this.H)) {
        }
        if (iArr[r13] != 0) {
        }
    }

    public void J0() {
        oo9 oo9Var = new oo9(getParentActivity(), this.resourceProvider);
        this.Q = oo9Var;
        oo9Var.setSections(false);
    }

    public final View K0(int i) {
        for (int i2 = 0; i2 < this.Q.getChildCount(); i2++) {
            View childAt = this.Q.getChildAt(i2);
            this.Q.getClass();
            if (RecyclerView.U(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int L0() {
        return getMessagesController().r4.x2.f();
    }

    public int M0() {
        return 0;
    }

    public int N0() {
        return 0;
    }

    public final TLRPC.Document O0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0);
            }
        }
        return null;
    }

    public final long P0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet b0 = getMediaDataController().b0(stickerSet);
            if (!b0.documents.isEmpty()) {
                return b0.documents.get(0).id;
            }
        }
        return j;
    }

    public int Q0() {
        return 2131752343;
    }

    public int R0() {
        return getMessagesController().r4.o2.f();
    }

    public int S0() {
        return 2131752344;
    }

    public int T0() {
        return 0;
    }

    public int U0() {
        return 3;
    }

    public int V0() {
        return getMessagesController().r4.n2.f();
    }

    public int W0() {
        return 2131752249;
    }

    public int X0() {
        return 0;
    }

    public int Y0() {
        return 0;
    }

    public int Z0() {
        return 2131752187;
    }

    public int a1() {
        return getMessagesController().r4.w2.f();
    }

    public int b1() {
        return 2131752188;
    }

    public final boolean c1() {
        return (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && dm3.a(this.y, this.H) && fj2.t(this.I, this.J)) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        t7 c;
        kq7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (O0 != null) {
            int F = yg2.F(O0);
            this.f = F;
            this.e = F;
            long G = yg2.G(O0);
            this.n = G;
            this.h = G;
            int I = yg2.I(O0);
            this.s = I;
            this.r = I;
            long J = yg2.J(O0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = O0.emoji_status;
            this.H = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull P0 = getMessagesController().P0(j);
        if (P0 != null) {
            TLRPC.WallPaper wallPaper = P0.wallpaper;
            this.J = wallPaper;
            this.I = wallPaper;
            String h = fj2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.K = this.I;
            }
        }
        u8 u8Var = new u8(this, (byte) 22);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setTitle(qo6.M0(2131752360, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(u8Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setTitle(qo6.M0(2131752360, null));
            this.actionBar.setActionBarMenuOnItemClick(u8Var);
        }
        qj9 qj9Var = new qj9(R.raw.sun_outline, an.M(28.0f), an.M(28.0f), true, null);
        this.O = qj9Var;
        qj9Var.h = true;
        if (this.N) {
            qj9Var.I(35);
            this.O.L(36);
        } else {
            qj9Var.L(0);
            this.O.I(0);
        }
        this.O.d0 = true;
        int u0 = ord.u0(ord.D9, this.resourceProvider);
        this.O.M(u0, "Sunny");
        this.O.M(u0, "Path 6");
        this.O.M(u0, "Path");
        this.O.M(u0, "Path 5");
        n4b n4bVar2 = this.simpleActionBar;
        if (n4bVar2 != null) {
            t4b E = n4bVar2.E();
            qj9 qj9Var2 = this.O;
            E.getClass();
            c = E.b(1, 0, null, qj9Var2, an.M(48.0f), null);
        } else {
            c = this.actionBar.y().c(1, this.O);
        }
        this.P = c;
        FrameLayout frameLayout = new FrameLayout(context);
        r1();
        J0();
        if (this.d) {
            this.Q.setBackgroundColor(getThemedColor(ord.U6));
        } else {
            setHasOwnBackground(true);
            this.Q.setSectionsDrawBackground(true);
        }
        oo9 oo9Var = this.Q;
        hk1 hk1Var = new hk1(this);
        this.R = hk1Var;
        oo9Var.setAdapter(hk1Var);
        new rh5(3);
        this.Q.setLayoutManager(new xh6());
        frameLayout.addView(this.Q, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 0.0f, this.d ? 68.0f : 0.0f));
        this.Q.setOnItemClickListener(new k0(this, P0, (byte) 5));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.Q.setItemAnimator(lh3Var);
        z71 z71Var = new z71(this.resourceProvider, context, true);
        z71Var.setRoundRadius(24);
        this.T = z71Var;
        z71Var.i(qo6.M0(2131754171, null), false, true);
        this.T.setOnClickListener(new t91(this, (byte) 9));
        m1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S = frameLayout2;
        if (this.d) {
            qsd.h(ord.U6, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.S));
        }
        this.S.addView(this.T, tzg.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.S, tzg.e(-1, 68, 80));
        setBulletinDelegate(new i00(this, (byte) 6));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public boolean d1() {
        return false;
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.v3;
        byte b = 2;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                l1((opc) objArr[0]);
            }
        } else if (i == e38.Y2) {
            if (((Boolean) objArr[1]).booleanValue()) {
                return;
            }
            getMessagesController().I0().a(j, new yj1(this, b));
        } else if (i == e38.A1 && j == ((Long) objArr[0]).longValue()) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var == null || yw5Var.getLastFragment() != this) {
                removeSelfFromStack();
            } else {
                finishFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(TLRPC.ChatFull chatFull, View view, int i) {
        long j;
        long f;
        byte b = 0;
        if (!(view instanceof ik1)) {
            if (i == this.i0) {
                this.s = -1;
                this.x = 0L;
                if (this.H instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.H = null;
                }
                q1();
                m1(true);
                r1();
                o1(true);
                return;
            }
            if (i == this.b0) {
                Activity parentActivity = getParentActivity();
                krd krdVar = this.resourceProvider;
                yj1 yj1Var = new yj1(this, b);
                kb5 kb5Var = new kb5(this);
                opc opcVar = this.c;
                int i2 = ti2.e2;
                t42 t42Var = new t42(parentActivity, this, false, false, false, krdVar);
                t42Var.Y0(qo6.M0(2131752062, null));
                t42Var.g3 = new ji2(t42Var, opcVar, krdVar, kb5Var, this.a, yj1Var, this);
                t42Var.X0(1, false);
                t42Var.v0();
                t42Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                t42Var.show();
                return;
            }
            return;
        }
        int i3 = this.n0;
        long j2 = this.a;
        if (i == i3) {
            if (chatFull != null) {
                pp5 pp5Var = new pp5(-j2);
                pp5Var.r0(chatFull);
                presentFragment(pp5Var);
                return;
            }
            return;
        }
        if (i == this.Y) {
            f = this.n;
        } else if (i == this.g0) {
            f = this.x;
        } else {
            if (i != this.j0) {
                j = 0;
                if (i != this.l0) {
                    int T0 = T0();
                    opc opcVar2 = this.c;
                    if (opcVar2 != null && opcVar2.level < T0) {
                        i1(29);
                        return;
                    }
                    pp5 pp5Var2 = new pp5(-j2, 0);
                    pp5Var2.r0(chatFull);
                    presentFragment(pp5Var2);
                    return;
                }
                ik1 ik1Var = (ik1) view;
                boolean z = i == this.j0;
                xj1 xj1Var = new xj1(this, i, view);
                int u0 = this.H instanceof TLRPC.TL_emojiStatusCollectible ? ord.u0(ord.p6, this.resourceProvider) : ik1Var.f;
                if (this.U == null) {
                    nn nnVar = ik1Var.c;
                    gja[] gjaVarArr = new gja[1];
                    boolean z2 = ((float) (ik1Var.getHeight() + ik1Var.getTop())) > ((float) this.Q.getMeasuredHeight()) / 2.0f;
                    float M = an.M(330.0f);
                    Point point = an.q;
                    int min = (int) Math.min(M, point.y * 0.75f);
                    int min2 = (int) Math.min(an.M(324.0f), point.x * 0.95f);
                    Drawable[] drawableArr = nnVar.f;
                    Drawable drawable = drawableArr[1];
                    if (drawable != null) {
                        if (drawable instanceof pn) {
                            ((pn) drawable).n(nnVar);
                        }
                        drawableArr[1] = null;
                    }
                    nnVar.f();
                    ik1Var.f();
                    Rect rect = an.Q;
                    rect.set(nnVar.getBounds());
                    int M2 = z2 ? (an.M(12.0f) + (-rect.centerY())) - min : (-(ik1Var.getHeight() - rect.centerY())) - an.M(16.0f);
                    ck1 ck1Var = new ck1(this, this, getParentActivity(), Integer.valueOf(rect.centerX() - (point.x - min2)), z ? z2 ? 10 : 9 : z2 ? 5 : 7, getResourceProvider(), z2 ? 24 : 16, u0, xj1Var, gjaVarArr);
                    ck1Var.k1 = true;
                    ck1Var.setSelected(j == 0 ? null : Long.valueOf(j));
                    ck1Var.setSaveState(3);
                    ck1Var.x(nnVar, ik1Var);
                    dk1 dk1Var = new dk1(this, ck1Var);
                    this.U = dk1Var;
                    gjaVarArr[0] = dk1Var;
                    dk1Var.showAsDropDown(ik1Var, 0, M2, 53);
                    gjaVarArr[0].a();
                    return;
                }
                return;
            }
            TLRPC.EmojiStatus emojiStatus = this.H;
            f = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible ? ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id : dm3.f(emojiStatus);
        }
        j = f;
        if (i != this.l0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(uj1 uj1Var) {
        int i;
        int i2;
        if (this.e != this.f) {
            bq7 bq7Var = getMessagesController().K3;
            aq7 d = bq7Var == null ? null : bq7Var.d(this.f);
            if (d != null && d.l(this.d) > this.b) {
                i = d.l(this.d);
                if (this.r != this.s) {
                    bq7 bq7Var2 = getMessagesController().L3;
                    aq7 d2 = bq7Var2 != null ? bq7Var2.d(this.s) : null;
                    if (d2 != null && d2.l(this.d) > this.b) {
                        i = d2.l(this.d);
                        i2 = 24;
                        int i3 = i;
                        if (this.h != this.n && getMessagesController().r4.m2.f() > this.b) {
                            i2 = 27;
                        }
                        if (this.w != this.x && V0() > this.b) {
                            i2 = 28;
                        }
                        byte b = 26;
                        if (!dm3.a(this.y, this.H) && R0() > this.b) {
                            i2 = !(this.H instanceof TLRPC.TL_emojiStatusCollectible) ? 26 : 25;
                        }
                        if (!fj2.t(this.I, this.J)) {
                            i2 = !TextUtils.isEmpty(fj2.h(this.J)) ? 22 : 23;
                        }
                        int i4 = i2;
                        if (getParentActivity() == null || getParentActivity() == null) {
                            return;
                        }
                        bk1 bk1Var = new bk1(this, getParentActivity(), i4, this.currentAccount, getResourceProvider(), i3);
                        bk1Var.n1(uj1Var);
                        bk1Var.m1(this.c, true);
                        long j = this.a;
                        bk1Var.o1(j);
                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                        if (O0 != null) {
                            bk1Var.K2 = new b31(this, O0, b);
                        }
                        showDialog(bk1Var);
                        this.T.setLoading(false);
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
                byte b2 = 26;
                if (!dm3.a(this.y, this.H)) {
                    if (!(this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
                    }
                }
                if (!fj2.t(this.I, this.J)) {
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
        if (this.r != this.s) {
        }
        i2 = 20;
        int i322 = i;
        if (this.h != this.n) {
        }
        if (this.w != this.x) {
        }
        byte b22 = 26;
        if (!dm3.a(this.y, this.H)) {
        }
        if (!fj2.t(this.I, this.J)) {
        }
        int i422 = i2;
        if (getParentActivity() == null) {
        }
    }

    public final void g1() {
        krd krdVar = this.resourceProvider;
        if (krdVar instanceof tk1) {
            uk1 uk1Var = ((tk1) krdVar).a;
            uk1Var.N = !uk1Var.N;
            uk1Var.s1();
            uk1Var.o1(false);
        } else {
            this.N = !this.N;
            s1();
        }
        j1(this.N, true);
        o1(false);
        ord.wm++;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        if (this.d) {
            return null;
        }
        return this.Q;
    }

    public final int h1() {
        int i = 0;
        if (this.e != this.f) {
            bq7 bq7Var = getMessagesController().K3;
            aq7 d = bq7Var == null ? null : bq7Var.d(this.f);
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().r4.m2.f());
        }
        if (this.r != this.s) {
            bq7 bq7Var2 = getMessagesController().L3;
            aq7 d2 = bq7Var2 != null ? bq7Var2.d(this.s) : null;
            if (d2 != null) {
                i = Math.max(i, d2.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, V0());
        }
        if (!dm3.a(this.y, this.H)) {
            i = Math.max(i, R0());
        }
        return !fj2.t(this.I, this.J) ? Math.max(i, a1()) : i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !c1() || this.b < h1();
    }

    public final void j1(boolean z, boolean z2) {
        if (this.t0 != z) {
            this.t0 = z;
            if (z2) {
                qj9 qj9Var = this.O;
                qj9Var.L(z ? qj9Var.e[0] : 0);
                qj9 qj9Var2 = this.O;
                if (qj9Var2 != null) {
                    qj9Var2.start();
                    return;
                }
                return;
            }
            int i = z ? this.O.e[0] - 1 : 0;
            this.O.J(i, false, true);
            this.O.L(i);
            t7 t7Var = this.P;
            if (t7Var != null) {
                t7Var.invalidate();
            }
        }
    }

    public final void k1() {
        if (getVisibleDialog() != null) {
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = qo6.M0(2131752359, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752358, null);
        alertDialog$Builder.g(qo6.M0(2131751292, null), new ve(this) { // from class: ak1
            public final /* synthetic */ uk1 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b2 = b;
                uk1 uk1Var = this.b;
                switch (b2) {
                    case 0:
                        uk1Var.finishFragment();
                        break;
                    default:
                        uk1Var.I0();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.j(qo6.M0(2131754169, null), new ve(this) { // from class: ak1
            public final /* synthetic */ uk1 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b22 = b2;
                uk1 uk1Var = this.b;
                switch (b22) {
                    case 0:
                        uk1Var.finishFragment();
                        break;
                    default:
                        uk1Var.I0();
                        break;
                }
            }
        });
        showDialog(dfVar);
        qsd.X((TextView) dfVar.d(-2), ord.k7, getResourceProvider());
    }

    public final void l1(opc opcVar) {
        if (opcVar != null) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.a));
            this.c = opcVar;
            int i = opcVar.level;
            this.b = i;
            if (O0 != null) {
                O0.level = i;
            }
            hk1 hk1Var = this.R;
            if (hk1Var != null) {
                hk1Var.f();
            }
            m1(true);
        }
    }

    public void m1(boolean z) {
        if (this.T == null || this.c == null) {
            return;
        }
        int h1 = h1();
        if (this.b >= h1) {
            this.T.g(null, z);
            return;
        }
        if (this.M == null) {
            this.M = new SpannableStringBuilder("l");
            hr2 hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
            hr2Var.n = 1;
            this.M.setSpan(hr2Var, 0, 1, 33);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.M).append((CharSequence) qo6.G(h1, "BoostLevelRequired", new Object[0]));
        this.T.g(spannableStringBuilder, z);
    }

    public void o1(boolean z) {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.updateColors();
        } else {
            this.actionBar.setTitleColor((!this.d || this.s == -1) ? getThemedColor(ord.u8) : -1);
            this.actionBar.L((!this.d || this.s == -1) ? getThemedColor(ord.p8) : -1, false);
            this.actionBar.K(getThemedColor(ord.n8), false);
        }
        if (z) {
            return;
        }
        this.R.f();
        an.e0(this.Q, new wo0(this));
        if (this.d) {
            this.S.setBackgroundColor(getThemedColor(ord.U6));
        }
        this.T.updateColors();
        setNavigationBarColor(getNavigationBarColor());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b < h1() || !c1()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        k1();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public boolean onFragmentCreate() {
        getMediaDataController().b1();
        getNotificationCenter().b(this, e38.Y2);
        getNotificationCenter().b(this, e38.v3);
        getNotificationCenter().b(this, e38.A1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.Y2);
        getNotificationCenter().n(this, e38.v3);
        getNotificationCenter().n(this, e38.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.d || this.S == null) {
            return;
        }
        int M = an.M(68.0f) + i4;
        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.S.setLayoutParams(layoutParams);
        }
        if (this.S.getPaddingLeft() != i || this.S.getPaddingRight() != i3 || this.S.getPaddingBottom() != i4) {
            this.S.setPadding(i, 0, i3, i4);
        }
        wi0.i(this.Q, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), an.M(68.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            H0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t26 t26Var = this.mSystemInsets;
        onInsets(t26Var.a, t26Var.b, t26Var.c, t26Var.d);
    }

    public final void p1(boolean z) {
        vh7 messageObject;
        View K0 = K0(this.W);
        View K02 = K0(this.X ? 1 : 0);
        View K03 = K0(this.Y);
        View K04 = K0(this.a0);
        if (K0 instanceof oud) {
            oud oudVar = (oud) K0;
            wf2[] cells = oudVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                wf2 wf2Var = cells[i];
                if (wf2Var != null && (messageObject = wf2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = n39.e(this.L, this.currentAccount, this.J, this.N);
            this.L = e;
            oudVar.setOverrideBackground(e);
        }
        if (K02 instanceof uk8) {
            ((uk8) K02).a(this.f, z);
        } else if (K02 instanceof lk1) {
            ((lk1) K02).a(this.f, z);
        }
        if (K03 instanceof ik1) {
            ik1 ik1Var = (ik1) K03;
            ik1Var.a(this.currentAccount, this.f, true);
            ik1Var.c(this.n, false, z);
        }
        if (K04 instanceof sk1) {
            sk1 sk1Var = (sk1) K04;
            String h = fj2.h(this.J);
            if (h == null && this.J == null && this.K != null) {
                h = "❌";
            }
            sk1Var.a(h, z);
            sk1Var.setGalleryWallpaper(this.K);
        }
    }

    public final void q1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View K0 = K0(this.d0);
        View K02 = K0(this.f0);
        View K03 = K0(this.g0);
        View K04 = K0(this.j0);
        View K05 = K0(this.l0);
        View K06 = K0(this.n0);
        if (K0 instanceof nk1) {
            TLRPC.EmojiStatus emojiStatus = this.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                nk1 nk1Var = (nk1) K0;
                mk1 mk1Var = nk1Var.b;
                aq7 a = aq7.a(emojiStatus);
                mk1Var.c(a, true);
                nk1Var.a.c(a, true);
                mk1Var.d(((TLRPC.TL_emojiStatusCollectible) this.H).pattern_document_id, true, true);
            } else {
                nk1 nk1Var2 = (nk1) K0;
                mk1 mk1Var2 = nk1Var2.b;
                int i = this.s;
                mk1Var2.b(i, true);
                nk1Var2.a.b(nk1Var2.h.currentAccount, i, true);
                mk1Var2.d(this.x, false, true);
            }
            nk1 nk1Var3 = (nk1) K0;
            mk1 mk1Var3 = nk1Var3.b;
            mk1Var3.e(dm3.f(this.H), false, true);
            mk1Var3.a(this.f);
            nk1Var3.updateColors();
        }
        if (K02 instanceof uk8) {
            ((uk8) K02).a(this.s, true);
        } else if (K02 instanceof lk1) {
            ((lk1) K02).a(this.f, true);
        }
        if (K03 instanceof ik1) {
            ik1 ik1Var = (ik1) K03;
            ik1Var.a(this.currentAccount, this.s, false);
            ik1Var.c(this.x, false, true);
        }
        if (K04 instanceof ik1) {
            TLRPC.EmojiStatus emojiStatus2 = this.H;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ik1) K04).b(aq7.a(emojiStatus2));
            } else {
                ((ik1) K04).a(this.currentAccount, this.s, false);
            }
            ((ik1) K04).c(dm3.f(this.H), dm3.A(this.H), true);
        }
        boolean z = K05 instanceof ik1;
        long j = this.a;
        if (z) {
            ik1 ik1Var2 = (ik1) K05;
            ik1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull P0 = getMessagesController().P0(-j);
            if (P0 == null || (stickerSet2 = P0.emojiset) == null) {
                ik1Var2.c(0L, false, false);
            } else {
                ik1Var2.c(P0(stickerSet2), false, false);
            }
        }
        if (K06 instanceof ik1) {
            TLRPC.ChatFull P02 = getMessagesController().P0(-j);
            if (P02 == null || (stickerSet = P02.stickerset) == null) {
                ((ik1) K06).c(0L, false, false);
            } else {
                ((ik1) K06).d(O0(stickerSet));
            }
        }
        r1();
    }

    public void r1() {
        hk1 hk1Var;
        hk1 hk1Var2;
        this.W = 0;
        this.X = true;
        this.Y = 2;
        this.Z = 3;
        this.a0 = 4;
        this.b0 = 5;
        this.c0 = 6;
        this.d0 = 7;
        this.f0 = 8;
        this.V = 10;
        this.g0 = 9;
        if (this.x != 0 || this.s >= 0 || (this.H instanceof TLRPC.TL_emojiStatusCollectible)) {
            boolean z = this.i0 >= 0;
            this.V = 11;
            this.i0 = 10;
            if (!z && (hk1Var = this.R) != null) {
                hk1Var.i(10);
                this.R.g(this.g0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (hk1Var2 = this.R) != null) {
                hk1Var2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.j0 = i2 + 1;
        this.V = i2 + 3;
        this.k0 = i2 + 2;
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
    public final void s1() {
        SparseIntArray T0;
        int[] iArr;
        int i;
        mrd i2;
        View K0;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ord.Q0(string) == null || ord.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ord.Q0(string2) == null || !ord.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        nrd nrdVar = ord.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (nrdVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            nrd Q0 = !this.N ? ord.Q0(str2) : ord.Q0(str);
            this.v0.clear();
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? ord.T0(null, str3, strArr) : ord.T0(new File(Q0.b), null, strArr);
            iArr = ord.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.v0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.v0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.v0);
            }
            this.C0.setColor(ord.u0(ord.X6, this.resourceProvider));
            this.L = n39.e(this.L, this.currentAccount, this.J, this.N);
            K0 = K0(this.W);
            if (K0 instanceof oud) {
                return;
            }
            ((oud) K0).setOverrideBackground(this.L);
            return;
        }
        str = string;
        if (!this.N) {
        }
        this.v0.clear();
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        iArr = ord.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        this.C0.setColor(ord.u0(ord.X6, this.resourceProvider));
        this.L = n39.e(this.L, this.currentAccount, this.J, this.N);
        K0 = K0(this.W);
        if (K0 instanceof oud) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setResourceProvider(krd krdVar) {
        this.u0 = krdVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public void i1(int i) {
    }
}
