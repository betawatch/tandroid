// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a77 extends fe {
    public static final short J0;
    public boolean A0;
    public int B0;
    public int C0;
    public int D0;
    public Interpolator E0;
    public final Interpolator F0;
    public final Interpolator G0;
    public Button H;
    public final AccessibilityManager H0;
    public Button I;
    public final rz3 I0;
    public ImageButton J;
    public MediaRouteExpandCollapseButton K;
    public FrameLayout L;
    public LinearLayout M;
    public FrameLayout N;
    public ImageView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public final boolean S;
    public final boolean T;
    public LinearLayout U;
    public RelativeLayout V;
    public LinearLayout W;
    public View X;
    public OverlayListView Y;
    public z67 Z;
    public ArrayList a0;
    public HashSet b0;
    public HashSet c0;
    public HashSet d0;
    public SeekBar e0;
    public y67 f0;
    public h87 g0;
    public final j87 h;
    public int h0;
    public int i0;
    public int j0;
    public final int k0;
    public HashMap l0;
    public bb4 m0;
    public final l67 n;
    public final x67 n0;
    public PlaybackStateCompat o0;
    public MediaDescriptionCompat p0;
    public w67 q0;
    public final h87 r;
    public Bitmap r0;
    public final Context s;
    public Uri s0;
    public boolean t0;
    public Bitmap u0;
    public int v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public boolean x0;
    public int y;
    public boolean y0;
    public boolean z0;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
        J0 = (short) 30000;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a77(Context context) {
        super(r5, r1 == 0 ? nff.e(r5) : r1);
        byte b = 1;
        ContextThemeWrapper a = nff.a(context, true);
        int g = nff.g(a, R.attr.mediaRouteTheme);
        this.S = true;
        this.I0 = new rz3(this, (byte) 27);
        Context context2 = getContext();
        this.s = context2;
        this.n0 = new x67(this, (byte) 0);
        this.h = j87.d(context2);
        this.T = j87.g();
        this.n = new l67(this, b);
        this.r = j87.f();
        p(j87.e());
        this.k0 = context2.getResources().getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_padding_top);
        this.H0 = (AccessibilityManager) context2.getSystemService("accessibility");
        this.F0 = AnimationUtils.loadInterpolator(a, R.interpolator.mr_linear_out_slow_in);
        this.G0 = AnimationUtils.loadInterpolator(a, R.interpolator.mr_fast_out_slow_in);
    }

    public static void o(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public final void f(int i, View view) {
        t67 t67Var = new t67(view.getLayoutParams().height, i, view, (byte) 0);
        t67Var.setDuration(this.B0);
        t67Var.setInterpolator(this.E0);
        view.startAnimation(t67Var);
    }

    public final boolean h() {
        return (this.p0 == null && this.o0 == null) ? false : true;
    }

    public final void i(boolean z) {
        OverlayListView overlayListView;
        HashSet hashSet;
        int firstVisiblePosition = this.Y.getFirstVisiblePosition();
        int i = 0;
        while (true) {
            int childCount = this.Y.getChildCount();
            overlayListView = this.Y;
            if (i >= childCount) {
                break;
            }
            View childAt = overlayListView.getChildAt(i);
            h87 h87Var = (h87) this.Z.getItem(firstVisiblePosition + i);
            if (!z || (hashSet = this.b0) == null || !hashSet.contains(h87Var)) {
                ((LinearLayout) childAt.findViewById(R.id.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
            i++;
        }
        ArrayList arrayList = overlayListView.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            n98 n98Var = (n98) obj;
            n98Var.j = true;
            n98Var.k = true;
            bb4 bb4Var = n98Var.l;
            if (bb4Var != null) {
                a77 a77Var = (a77) bb4Var.c;
                a77Var.d0.remove((h87) bb4Var.b);
                a77Var.Z.notifyDataSetChanged();
            }
        }
        if (z) {
            return;
        }
        j(false);
    }

    public final void j(boolean z) {
        this.b0 = null;
        this.c0 = null;
        this.z0 = false;
        if (this.A0) {
            this.A0 = false;
            t(z);
        }
        this.Y.setEnabled(true);
    }

    public final int k(int i, int i2) {
        float f = this.y;
        return (int) (i >= i2 ? ((f * i2) / i) + 0.5f : ny6.b(f, 9.0f, 16.0f, 0.5f));
    }

    public final int l(boolean z) {
        if (!z && this.W.getVisibility() != 0) {
            return 0;
        }
        int paddingBottom = this.U.getPaddingBottom() + this.U.getPaddingTop();
        if (z) {
            paddingBottom += this.V.getMeasuredHeight();
        }
        if (this.W.getVisibility() == 0) {
            paddingBottom += this.W.getMeasuredHeight();
        }
        return (z && this.W.getVisibility() == 0) ? this.X.getMeasuredHeight() + paddingBottom : paddingBottom;
    }

    public final boolean n() {
        h87 h87Var = this.r;
        return h87Var.e() && DesugarCollections.unmodifiableList(h87Var.v).size() > 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x = true;
        this.h.a(b87.c, this.n, 2);
        p(j87.e());
    }

    @Override // fe, eq, hu2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setContentView(R.layout.mr_controller_material_dialog_b);
        findViewById(android.R.id.button3).setVisibility(8);
        v67 v67Var = new v67(this, (byte) 0);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mr_expandable_area);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new v67(this, (byte) 1));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.mr_dialog_area);
        this.M = linearLayout;
        linearLayout.setOnClickListener(new r67());
        Context context = this.s;
        int f = nff.f(context, R.attr.colorPrimary);
        if (lq2.g(f, nff.f(context, android.R.attr.colorBackground)) < 3.0d) {
            f = nff.f(context, R.attr.colorAccent);
        }
        Button button = (Button) findViewById(android.R.id.button2);
        this.H = button;
        button.setText(R.string.mr_controller_disconnect);
        this.H.setTextColor(f);
        this.H.setOnClickListener(v67Var);
        Button button2 = (Button) findViewById(android.R.id.button1);
        this.I = button2;
        button2.setText(R.string.mr_controller_stop_casting);
        this.I.setTextColor(f);
        this.I.setOnClickListener(v67Var);
        this.R = (TextView) findViewById(R.id.mr_name);
        ((ImageButton) findViewById(R.id.mr_close)).setOnClickListener(v67Var);
        this.N = (FrameLayout) findViewById(R.id.mr_default_control);
        v67 v67Var2 = new v67(this, (byte) 2);
        ImageView imageView = (ImageView) findViewById(R.id.mr_art);
        this.O = imageView;
        imageView.setOnClickListener(v67Var2);
        findViewById(R.id.mr_control_title_container).setOnClickListener(v67Var2);
        this.U = (LinearLayout) findViewById(R.id.mr_media_main_control);
        this.X = findViewById(R.id.mr_control_divider);
        this.V = (RelativeLayout) findViewById(R.id.mr_playback_control);
        this.P = (TextView) findViewById(R.id.mr_control_title);
        this.Q = (TextView) findViewById(R.id.mr_control_subtitle);
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_control_playback_ctrl);
        this.J = imageButton;
        imageButton.setOnClickListener(v67Var);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.mr_volume_control);
        this.W = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(R.id.mr_volume_slider);
        this.e0 = seekBar;
        h87 h87Var = this.r;
        seekBar.setTag(h87Var);
        y67 y67Var = new y67(this);
        this.f0 = y67Var;
        this.e0.setOnSeekBarChangeListener(y67Var);
        this.Y = (OverlayListView) findViewById(R.id.mr_volume_group_list);
        this.a0 = new ArrayList();
        z67 z67Var = new z67(this, this.Y.getContext(), this.a0);
        this.Z = z67Var;
        this.Y.setAdapter((ListAdapter) z67Var);
        this.d0 = new HashSet();
        LinearLayout linearLayout3 = this.U;
        OverlayListView overlayListView = this.Y;
        boolean n = n();
        int f2 = nff.f(context, R.attr.colorPrimary);
        int f3 = nff.f(context, R.attr.colorPrimaryDark);
        if (n && nff.b(context) == -570425344) {
            f3 = f2;
            f2 = -1;
        }
        linearLayout3.setBackgroundColor(f2);
        overlayListView.setBackgroundColor(f3);
        linearLayout3.setTag(Integer.valueOf(f2));
        overlayListView.setTag(Integer.valueOf(f3));
        MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) this.e0;
        LinearLayout linearLayout4 = this.U;
        int b = nff.b(context);
        if (Color.alpha(b) != 255) {
            b = lq2.k(b, ((Integer) linearLayout4.getTag()).intValue());
        }
        mediaRouteVolumeSlider.a(b, b);
        HashMap hashMap = new HashMap();
        this.l0 = hashMap;
        hashMap.put(h87Var, this.e0);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(R.id.mr_group_expand_collapse);
        this.K = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.r = new v67(this, (byte) 3);
        this.E0 = this.y0 ? this.F0 : this.G0;
        this.B0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_animation_duration_ms);
        this.C0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_in_duration_ms);
        this.D0 = context.getResources().getInteger(R.integer.mr_controller_volume_group_list_fade_out_duration_ms);
        this.w = true;
        s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.h.h(this.n);
        p(null);
        this.x = false;
        super.onDetachedFromWindow();
    }

    @Override // fe, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 25 && i != 24) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.T || !this.y0) {
            this.r.k(i == 25 ? -1 : 1);
        }
        return true;
    }

    @Override // fe, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 25 || i == 24) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public final void p(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        PlaybackStateCompat h;
        bb4 bb4Var = this.m0;
        x67 x67Var = this.n0;
        if (bb4Var != null) {
            bb4Var.I(x67Var);
            this.m0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.x) {
            return;
        }
        bb4 bb4Var2 = new bb4(this.s, mediaSessionCompat$Token);
        this.m0 = bb4Var2;
        bb4Var2.z(x67Var);
        MediaMetadata metadata = ((a) this.m0.b).a.getMetadata();
        if (metadata != null) {
            rt rtVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        this.p0 = mediaMetadataCompat == null ? null : mediaMetadataCompat.a();
        a aVar = (a) this.m0.b;
        MediaSessionCompat$Token mediaSessionCompat$Token2 = aVar.e;
        if (mediaSessionCompat$Token2.a() != null) {
            try {
                h = mediaSessionCompat$Token2.a().h();
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
            }
            this.o0 = h;
            r();
            q(false);
        }
        PlaybackState playbackState = aVar.a.getPlaybackState();
        h = playbackState != null ? PlaybackStateCompat.a(playbackState) : null;
        this.o0 = h;
        r();
        q(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        boolean z2;
        boolean z3;
        PlaybackStateCompat playbackStateCompat;
        int i;
        int i2;
        boolean z4 = true;
        if (this.g0 != null) {
            this.w0 = true;
            this.x0 |= z;
            return;
        }
        this.w0 = false;
        this.x0 = false;
        h87 h87Var = this.r;
        if (!h87Var.g() || h87Var.d()) {
            dismiss();
            return;
        }
        if (this.w) {
            this.R.setText(h87Var.d);
            this.H.setVisibility(h87Var.j ? 0 : 8);
            if (this.t0) {
                Bitmap bitmap = this.u0;
                if (bitmap == null || !bitmap.isRecycled()) {
                    this.O.setImageBitmap(this.u0);
                    this.O.setBackgroundColor(this.v0);
                } else {
                    Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.u0);
                }
                this.t0 = false;
                this.u0 = null;
                this.v0 = 0;
            }
            boolean z5 = this.T;
            if (z5 || !n()) {
                if ((!this.y0 || z5) && this.S) {
                    if (((!h87Var.e() || j87.g()) ? h87Var.o : 0) == 1) {
                        if (this.W.getVisibility() == 8) {
                            this.W.setVisibility(0);
                            this.e0.setMax(h87Var.q);
                            this.e0.setProgress(h87Var.p);
                            this.K.setVisibility(n() ? 0 : 8);
                        }
                    }
                }
                this.W.setVisibility(8);
            } else {
                this.W.setVisibility(8);
                this.y0 = true;
                this.Y.setVisibility(0);
                this.E0 = this.y0 ? this.F0 : this.G0;
                t(false);
            }
            if (h()) {
                MediaDescriptionCompat mediaDescriptionCompat = this.p0;
                CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b;
                boolean isEmpty = TextUtils.isEmpty(charSequence);
                MediaDescriptionCompat mediaDescriptionCompat2 = this.p0;
                CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c : null;
                boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
                if (h87Var.r != -1) {
                    this.P.setText(R.string.mr_controller_casting_screen);
                } else {
                    PlaybackStateCompat playbackStateCompat2 = this.o0;
                    if (playbackStateCompat2 == null || playbackStateCompat2.a == 0) {
                        this.P.setText(R.string.mr_controller_no_media_selected);
                    } else {
                        if (!isEmpty) {
                            this.P.setText(charSequence);
                            z2 = true;
                        } else if (isEmpty2) {
                            this.P.setText(R.string.mr_controller_no_info_available);
                        } else {
                            z2 = false;
                        }
                        if (isEmpty2) {
                            z3 = false;
                        } else {
                            this.Q.setText(charSequence2);
                            z3 = true;
                        }
                        this.P.setVisibility(!z2 ? 0 : 8);
                        this.Q.setVisibility(!z3 ? 0 : 8);
                        playbackStateCompat = this.o0;
                        if (playbackStateCompat != null) {
                            int i3 = playbackStateCompat.a;
                            boolean z6 = i3 == 6 || i3 == 3;
                            Context context = this.J.getContext();
                            PlaybackStateCompat playbackStateCompat3 = this.o0;
                            if (z6) {
                                long j = playbackStateCompat3.e;
                                if ((514 & j) != 0) {
                                    i = R.attr.mediaRoutePauseDrawable;
                                    i2 = R.string.mr_controller_pause;
                                } else {
                                    if ((j & 1) != 0) {
                                        i = R.attr.mediaRouteStopDrawable;
                                        i2 = R.string.mr_controller_stop;
                                    }
                                    z4 = false;
                                    i = 0;
                                    i2 = 0;
                                }
                                this.J.setVisibility(z4 ? 0 : 8);
                                if (z4) {
                                    this.J.setImageResource(nff.g(context, i));
                                    this.J.setContentDescription(context.getResources().getText(i2));
                                }
                            } else {
                                if ((playbackStateCompat3.e & 516) != 0) {
                                    i = R.attr.mediaRoutePlayDrawable;
                                    i2 = R.string.mr_controller_play;
                                    this.J.setVisibility(z4 ? 0 : 8);
                                    if (z4) {
                                    }
                                }
                                z4 = false;
                                i = 0;
                                i2 = 0;
                                this.J.setVisibility(z4 ? 0 : 8);
                                if (z4) {
                                }
                            }
                        }
                    }
                }
                z3 = false;
                z2 = true;
                this.P.setVisibility(!z2 ? 0 : 8);
                this.Q.setVisibility(!z3 ? 0 : 8);
                playbackStateCompat = this.o0;
                if (playbackStateCompat != null) {
                }
            }
            t(z);
        }
    }

    public final void r() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.p0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        w67 w67Var = this.q0;
        if (w67Var == null) {
            bitmap2 = this.r0;
            uri2 = this.s0;
        } else {
            Bitmap bitmap3 = w67Var.a;
            uri2 = w67Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 == bitmap) {
            if (bitmap2 != null) {
                return;
            }
            if (uri2 != null) {
                if (uri2.equals(uri)) {
                    return;
                }
            } else if (uri == null) {
                return;
            }
        }
        if (!n() || this.T) {
            w67 w67Var2 = this.q0;
            if (w67Var2 != null) {
                w67Var2.cancel(true);
            }
            w67 w67Var3 = new w67(this);
            this.q0 = w67Var3;
            w67Var3.execute(new Void[0]);
        }
    }

    public final void s() {
        Context context = this.s;
        int a = mff.a(context);
        getWindow().setLayout(a, -2);
        View decorView = getWindow().getDecorView();
        this.y = (a - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = context.getResources();
        this.h0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_icon_size);
        this.i0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_item_height);
        this.j0 = resources.getDimensionPixelSize(R.dimen.mr_controller_volume_group_list_max_height);
        this.r0 = null;
        this.s0 = null;
        r();
        q(false);
    }

    public final void t(boolean z) {
        this.N.requestLayout();
        this.N.getViewTreeObserver().addOnGlobalLayoutListener(new s67(this, z));
    }

    public final void u(boolean z) {
        int i = 0;
        this.X.setVisibility((this.W.getVisibility() == 0 && z) ? 0 : 8);
        LinearLayout linearLayout = this.U;
        if (this.W.getVisibility() == 8 && !z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }
}
