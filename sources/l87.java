// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l87 extends cr {
    public static final /* synthetic */ int n0 = 0;
    public final Context H;
    public boolean I;
    public boolean J;
    public long K;
    public final c1 L;
    public RecyclerView M;
    public j87 N;
    public k87 O;
    public HashMap P;
    public x87 Q;
    public HashMap R;
    public boolean S;
    public boolean T;
    public boolean U;
    public ImageButton V;
    public Button W;
    public ImageView X;
    public View Y;
    public ImageView Z;
    public TextView a0;
    public TextView b0;
    public String c0;
    public si4 d0;
    public final n77 e0;
    public final z87 f;
    public MediaDescriptionCompat f0;
    public c87 g0;
    public final b77 h;
    public Bitmap h0;
    public Uri i0;
    public boolean j0;
    public Bitmap k0;
    public int l0;
    public final boolean m0;
    public r87 n;
    public x87 r;
    public final ArrayList s;
    public final ArrayList w;
    public final ArrayList x;
    public final ArrayList y;

    static {
        Log.isLoggable("MediaRouteCtrlDialog", 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l87(Context context) {
        super(r2, r0 == 0 ? wzg.e(r2) : r0);
        ContextThemeWrapper a = wzg.a(context, false);
        int g = wzg.g(a, R.attr.mediaRouteTheme);
        this.n = r87.c;
        this.s = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.L = new c1(this, (byte) 9);
        Context context2 = getContext();
        this.H = context2;
        this.f = z87.d(context2);
        this.m0 = z87.g();
        this.h = new b77(this, (byte) 3);
        this.r = z87.f();
        this.e0 = new n77(this, (byte) 1);
        h(z87.e());
    }

    public final void e(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            x87 x87Var = (x87) list.get(size);
            if (x87Var.d() || !x87Var.g || !x87Var.h(this.n) || this.r == x87Var) {
                list.remove(size);
            }
        }
    }

    public final void f() {
        Bitmap bitmap;
        Uri uri;
        Uri uri2;
        Bitmap bitmap2;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        if (mediaDescriptionCompat == null) {
            uri = null;
            bitmap = null;
        } else {
            bitmap = mediaDescriptionCompat.e;
            uri = mediaDescriptionCompat.f;
        }
        c87 c87Var = this.g0;
        if (c87Var == null) {
            bitmap2 = this.h0;
            uri2 = this.i0;
        } else {
            Bitmap bitmap3 = c87Var.a;
            uri2 = c87Var.b;
            bitmap2 = bitmap3;
        }
        if (bitmap2 != bitmap || (bitmap2 == null && !Objects.equals(uri2, uri))) {
            c87 c87Var2 = this.g0;
            if (c87Var2 != null) {
                c87Var2.cancel(true);
            }
            c87 c87Var3 = new c87(this);
            this.g0 = c87Var3;
            c87Var3.execute(new Void[0]);
        }
    }

    public final void h(MediaSessionCompat$Token mediaSessionCompat$Token) {
        MediaMetadataCompat mediaMetadataCompat;
        si4 si4Var = this.d0;
        n77 n77Var = this.e0;
        if (si4Var != null) {
            si4Var.D(n77Var);
            this.d0 = null;
        }
        if (mediaSessionCompat$Token == null || !this.J) {
            return;
        }
        si4 si4Var2 = new si4(this.H, mediaSessionCompat$Token);
        this.d0 = si4Var2;
        si4Var2.y(n77Var);
        MediaMetadata metadata = ((a) this.d0.b).a.getMetadata();
        if (metadata != null) {
            pu puVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            mediaMetadataCompat.b = metadata;
        } else {
            mediaMetadataCompat = null;
        }
        this.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
        f();
        k();
    }

    public final void i(r87 r87Var) {
        if (r87Var == null) {
            no6.j("selector must not be null");
            return;
        }
        if (this.n.equals(r87Var)) {
            return;
        }
        this.n = r87Var;
        if (this.J) {
            z87 z87Var = this.f;
            b77 b77Var = this.h;
            z87Var.h(b77Var);
            z87Var.a(r87Var, b77Var, 1);
            l();
        }
    }

    public final void j() {
        Context context = this.H;
        getWindow().setLayout(!context.getResources().getBoolean(R.bool.is_tablet) ? -1 : vzg.a(context), context.getResources().getBoolean(R.bool.is_tablet) ? -2 : -1);
        this.h0 = null;
        this.i0 = null;
        f();
        k();
        n();
    }

    public final void k() {
        Bitmap bitmap;
        if ((this.Q != null || this.S) ? true : !this.I) {
            this.U = true;
            return;
        }
        this.U = false;
        if (!this.r.g() || this.r.d()) {
            dismiss();
        }
        if (!this.j0 || (((bitmap = this.k0) != null && bitmap.isRecycled()) || this.k0 == null)) {
            Bitmap bitmap2 = this.k0;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Log.w("MediaRouteCtrlDialog", "Can't set artwork image with recycled bitmap: " + this.k0);
            }
            this.Z.setVisibility(8);
            this.Y.setVisibility(8);
            this.X.setImageBitmap(null);
        } else {
            this.Z.setVisibility(0);
            this.Z.setImageBitmap(this.k0);
            this.Z.setBackgroundColor(this.l0);
            this.Y.setVisibility(0);
            Bitmap bitmap3 = this.k0;
            RenderScript create = RenderScript.create(this.H);
            Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap3);
            Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
            ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            create2.setRadius(10.0f);
            create2.setInput(createFromBitmap);
            create2.forEach(createTyped);
            Bitmap copy = bitmap3.copy(bitmap3.getConfig(), true);
            createTyped.copyTo(copy);
            createFromBitmap.destroy();
            createTyped.destroy();
            create2.destroy();
            create.destroy();
            this.X.setImageBitmap(copy);
        }
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.f0;
        CharSequence charSequence = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.b;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.f0;
        CharSequence charSequence2 = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.c : null;
        boolean isEmpty2 = TextUtils.isEmpty(charSequence2);
        TextView textView = this.a0;
        if (isEmpty) {
            textView.setText(this.c0);
        } else {
            textView.setText(charSequence);
        }
        TextView textView2 = this.b0;
        if (isEmpty2) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(charSequence2);
            this.b0.setVisibility(0);
        }
    }

    public final void l() {
        ArrayList arrayList = this.s;
        arrayList.clear();
        ArrayList arrayList2 = this.w;
        arrayList2.clear();
        ArrayList arrayList3 = this.x;
        arrayList3.clear();
        arrayList.addAll(DesugarCollections.unmodifiableList(this.r.v));
        w87 w87Var = this.r.a;
        z87.b();
        for (x87 x87Var : DesugarCollections.unmodifiableList(w87Var.b)) {
            al3 b = this.r.b(x87Var);
            if (b != null) {
                n87 n87Var = (n87) b.b;
                if (n87Var != null && n87Var.d) {
                    arrayList2.add(x87Var);
                }
                if (n87Var != null && n87Var.e) {
                    arrayList3.add(x87Var);
                }
            }
        }
        e(arrayList2);
        e(arrayList3);
        d77 d77Var = d77.d;
        Collections.sort(arrayList, d77Var);
        Collections.sort(arrayList2, d77Var);
        Collections.sort(arrayList3, d77Var);
        this.N.G();
    }

    public final void n() {
        if (this.J) {
            if (SystemClock.uptimeMillis() - this.K < 300) {
                c1 c1Var = this.L;
                c1Var.removeMessages(1);
                c1Var.sendEmptyMessageAtTime(1, this.K + 300);
                return;
            }
            if ((this.Q != null || this.S) ? true : !this.I) {
                this.T = true;
                return;
            }
            this.T = false;
            if (!this.r.g() || this.r.d()) {
                dismiss();
            }
            this.K = SystemClock.uptimeMillis();
            this.N.F();
        }
    }

    public final void o() {
        if (this.T) {
            n();
        }
        if (this.U) {
            k();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = true;
        this.f.a(this.n, this.h, 1);
        l();
        h(z87.e());
    }

    @Override // cr, bv2, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mr_cast_dialog);
        View decorView = getWindow().getDecorView();
        Context context = this.H;
        decorView.setBackgroundColor(context.getColor(wzg.h(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(R.id.mr_cast_close_button);
        this.V = imageButton;
        imageButton.setColorFilter(-1);
        this.V.setOnClickListener(new b87(this, (byte) 0));
        Button button = (Button) findViewById(R.id.mr_cast_stop_button);
        this.W = button;
        button.setTextColor(-1);
        this.W.setOnClickListener(new b87(this, (byte) 1));
        this.N = new j87(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mr_cast_list);
        this.M = recyclerView;
        recyclerView.setAdapter(this.N);
        this.M.setLayoutManager(new vh6());
        this.O = new k87(this);
        this.P = new HashMap();
        this.R = new HashMap();
        this.X = (ImageView) findViewById(R.id.mr_cast_meta_background);
        this.Y = findViewById(R.id.mr_cast_meta_black_scrim);
        this.Z = (ImageView) findViewById(R.id.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(R.id.mr_cast_meta_title);
        this.a0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(R.id.mr_cast_meta_subtitle);
        this.b0 = textView2;
        textView2.setTextColor(-1);
        this.c0 = context.getResources().getString(R.string.mr_cast_dialog_title_view_placeholder);
        this.I = true;
        j();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J = false;
        this.f.h(this.h);
        this.L.removeCallbacksAndMessages(null);
        h(null);
    }
}
