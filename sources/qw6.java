// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qw6 extends FrameLayout implements ypd {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public pw6 P;
    public final int Q;
    public final bpb R;
    public boolean S;
    public final ow6 a;
    public final j4b b;
    public final j4b c;
    public final bqd d;
    public final je0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public qw6(int i, int i2, bqd bqdVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = aee.w0;
        byte b = 0;
        this.R = new bpb(null, false);
        this.d = bqdVar;
        this.L = fqd.u0(fqd.s6, bqdVar);
        this.M = fqd.u0(fqd.h6, bqdVar);
        this.N = i2;
        this.e = new je0((bqd) null);
        ow6 ow6Var = new ow6(this, context, bqdVar);
        this.a = ow6Var;
        ow6Var.setRoundRadius(an.M(23.0f));
        boolean z2 = oo6.a0;
        addView(ow6Var, hyg.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        hrd.W(j4bVar, fqd.A6, bqdVar);
        j4bVar.setTextSize(17);
        j4bVar.setTypeface(an.o());
        j4bVar.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z3 = oo6.a0;
        addView(j4bVar, hyg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        q28.i(j4bVar);
        j4b j4bVar2 = new j4b(context);
        this.c = j4bVar2;
        j4bVar2.setTextSize(14);
        j4bVar2.setGravity((oo6.a0 ? 5 : 3) | 48);
        boolean z4 = oo6.a0;
        addView(j4bVar2, hyg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = fqd.Ei;
            f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, -1);
            drd M = hrd.M(i3);
            imageView.setBackground(d0);
            hrd.j(imageView, d0, null, M, bqdVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            hrd.s(imageView, fqd.Di, bqdVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, hyg.e(60, 64, (oo6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new nw6(this, b));
            imageView.setContentDescription(oo6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = fqd.s6;
        bqd bqdVar = this.d;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.h6, bqdVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        j4b j4bVar = this.c;
        if (j4bVar != null) {
            int textColor = j4bVar.getTextColor();
            if (textColor == this.L) {
                j4bVar.setTextColor(u0);
            } else if (textColor == this.M) {
                j4bVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        j4b j4bVar = this.c;
        j4b j4bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            j4bVar2.l("", false);
            j4bVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.N;
        if (imageView != null) {
            boolean c = this.P.c(this, false);
            imageView.setVisibility(c ? 0 : 4);
            boolean z2 = oo6.a0;
            j4bVar2.setLayoutParams(hyg.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, oo6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = oo6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            j4bVar.setLayoutParams(hyg.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = oo6.a0;
                j4bVar2.setLayoutParams(hyg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, oo6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = oo6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                j4bVar.setLayoutParams(hyg.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.J = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r15.equals(r10) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0069, code lost:
    
        if (r15.equals(r14.x) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i) {
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        TLRPC.UserStatus userStatus;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.User;
            ow6 ow6Var = this.a;
            j4b j4bVar = this.b;
            je0 je0Var = this.e;
            boolean z2 = true;
            j4b j4bVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = wp7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = chat.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    je0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        j4bVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        j4bVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        j4bVar2.setTextColor(i3);
                        j4bVar2.l(this.w, false);
                    } else {
                        j4bVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!xg2.T(chat) || chat.megagroup) {
                                j4bVar2.l(oo6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                j4bVar2.l(oo6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            j4bVar2.l(oo6.M0(2131748281, null), false);
                        } else if (xg2.t0(chat)) {
                            j4bVar2.l(oo6.M0(2131748277, null), false);
                        } else {
                            j4bVar2.l(oo6.M0(2131748280, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    ow6Var.g(chat, je0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = wp7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = nee.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            je0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                j4bVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = nee.r(user);
                }
                this.x = str2;
                j4bVar.l(w50.f(j4bVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                j4bVar2.setTextColor(this.L);
                j4bVar2.l(this.w, false);
            } else {
                String q = cm3.q(user);
                if (user.bot) {
                    j4bVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        j4bVar2.l(q, false);
                    } else if (user.bot_chat_history || this.I) {
                        j4bVar2.l(oo6.M0(2131752889, null), false);
                    } else {
                        j4bVar2.l(oo6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.Q;
                    if (j == aee.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || wp7.w1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                        j4bVar2.setTextColor(this.M);
                        j4bVar2.l(oo6.M0(2131747391, null), false);
                    } else {
                        j4bVar2.setTextColor(this.L);
                        j4bVar2.l(oo6.d0(i5, user, null, null), false);
                    }
                } else {
                    j4bVar2.l(q, false);
                    j4bVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            ow6Var.g(user, je0Var);
        }
    }

    public vg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public bpb getStoryAvatarParams() {
        return this.R;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J) {
            int i = this.O;
            if (i >= 0) {
                fqd.i0.setColor(fqd.u0(i, this.d));
            }
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? fqd.i0 : fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCustomImageVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public void setCustomRightImage(int i) {
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(this.h, fqd.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, hyg.e(52, 64, (oo6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(pw6 pw6Var) {
        this.P = pw6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        j4b j4bVar = this.b;
        hrd.q(j4bVar);
        j4bVar.setTextColor(i);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
