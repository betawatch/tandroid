// default package

import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dg8 extends FrameLayout {
    public xcd H;
    public float I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public rb8 P;
    public int a;
    public PhotoViewer b;
    public LinearLayout c;
    public TextView d;
    public TextView e;
    public aw3 f;
    public zf8 h;
    public RadialProgressView n;
    public c8 r;
    public String s;
    public ArrayList w;
    public String x;
    public boolean y;

    public final void a(boolean z) {
        rb8 rb8Var = this.P;
        boolean z2 = this.K;
        if (z) {
            if (z2) {
                return;
            }
            pm.r(rb8Var);
        } else if (z2) {
            pm.i3(rb8Var, 500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(int i) {
        float f;
        int i2;
        ArrayList arrayList = this.w;
        int videoDuration = getVideoDuration() / 1000;
        if (videoDuration > 100) {
            if (videoDuration <= 250) {
                i2 = ((int) (i / 2.0f)) / 25;
            } else if (videoDuration <= 500) {
                i2 = ((int) (i / 4.0f)) / 25;
            } else if (videoDuration <= 1000) {
                i2 = ((int) (i / 5.0f)) / 25;
            } else {
                f = i / 10.0f;
            }
            if (i2 >= arrayList.size()) {
                return (String) arrayList.get(i2);
            }
            return null;
        }
        f = i;
        i2 = (int) (f / 25.0f);
        if (i2 >= arrayList.size()) {
        }
    }

    public final boolean c() {
        if (this.n.getVisibility() != 0) {
            bh8 a = cc3.b().a();
            if (a != null) {
                a.b();
                pm.i3(new yf8(this, (byte) 0), 300L);
                return true;
            }
            this.h.setVisibility(0);
            PhotoViewer photoViewer = this.b;
            if (photoViewer.H != null && photoViewer.j0 != null) {
                photoViewer.W();
                photoViewer.d9.i(photoViewer.H, null, true);
                return true;
            }
        }
        return false;
    }

    public final void d() {
        if (this.K && this.y) {
            g("pauseVideo();");
            this.K = false;
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.O) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        if (this.K || !this.y) {
            return;
        }
        g("playVideo();");
        this.K = true;
        a(false);
    }

    public final void f(String str) {
        int videoDuration = getVideoDuration() / 1000;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (videoDuration > 15) {
            String[] split = str.split("\\|");
            String k = b50.k(new StringBuilder(), split[0].split("\\$")[0], "2/");
            String str2 = split[0].split("\\$N")[1];
            String str3 = split.length == 3 ? split[2].split("M#")[1] : split.length == 2 ? split[1].split("t#")[1] : split[3].split("M#")[1];
            int ceil = (int) (videoDuration <= 100 ? Math.ceil(videoDuration / 25.0f) : videoDuration <= 250 ? Math.ceil((videoDuration / 2.0f) / 25.0f) : videoDuration <= 500 ? Math.ceil((videoDuration / 4.0f) / 25.0f) : videoDuration <= 1000 ? Math.ceil((videoDuration / 5.0f) / 25.0f) : Math.ceil((videoDuration / 10.0f) / 25.0f));
            for (int i = 0; i < ceil; i++) {
                Locale locale = Locale.ROOT;
                arrayList.add(k + "M" + i + str2 + "&sigh=" + str3);
            }
        }
    }

    public final void g(String str) {
        this.f.evaluateJavascript(str, null);
    }

    public float getBufferedPosition() {
        return this.N;
    }

    public int getCurrentPosition() {
        return this.M;
    }

    public int getEmbedHeight() {
        xcd xcdVar = this.H;
        if (xcdVar != null) {
            return xcdVar.embed_height;
        }
        return 0;
    }

    public int getEmbedWidth() {
        xcd xcdVar = this.H;
        if (xcdVar != null) {
            return xcdVar.embed_width;
        }
        return 0;
    }

    public int getVideoDuration() {
        return this.L;
    }

    public WebView getWebView() {
        return this.f;
    }

    public final void h(long j) {
        boolean z = this.K;
        this.M = (int) j;
        if (z) {
            d();
            pm.i3(new uu((Object) this, j, (byte) 26), 100L);
        } else {
            g("seekTo(" + Math.round(j / 1000.0f) + ", true);");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        aw3 aw3Var = this.f;
        if (aw3Var.getParent() == this) {
            xcd xcdVar = this.H;
            int i3 = xcdVar.embed_width;
            if (i3 == 0) {
                i3 = 100;
            }
            int i4 = xcdVar.embed_height;
            int i5 = i4 != 0 ? i4 : 100;
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            float f = i3;
            float f2 = i5;
            float min = Math.min(size / f, size2 / f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aw3Var.getLayoutParams();
            int i6 = (int) (f * min);
            layoutParams.width = i6;
            int i7 = (int) (f2 * min);
            layoutParams.height = i7;
            layoutParams.topMargin = (size2 - i7) / 2;
            layoutParams.leftMargin = (size - i6) / 2;
        }
        super.onMeasure(i, i2);
    }

    public void setPlaybackSpeed(float f) {
        this.I = f;
        if (this.n.getVisibility() == 0) {
            this.J = true;
        } else if (this.y) {
            g("setPlaybackSpeed(" + f + ");");
        }
    }

    public void setTouchDisabled(boolean z) {
        this.O = z;
    }
}
