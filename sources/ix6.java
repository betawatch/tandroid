// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ix6 extends aa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ jx6 r;

    public ix6(jx6 jx6Var) {
        this.r = jx6Var;
        Context context = jx6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = xwe.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = xwe.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = xwe.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = xwe.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        jx6 jx6Var = this.r;
        arrayList.add(new gx6(jx6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = jx6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new gx6((gy6) obj));
        }
        f();
    }

    @Override // aa9
    public final int b() {
        return this.c.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((gx6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        gx6 gx6Var = (gx6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((fx6) xa9Var).v.setText(gx6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        hx6 hx6Var = (hx6) xa9Var;
        gy6 gy6Var = (gy6) gx6Var.a;
        View view = hx6Var.v;
        view.setVisibility(0);
        hx6Var.x.setVisibility(4);
        view.setOnClickListener(new ge3(hx6Var, gy6Var, b));
        hx6Var.y.setText(gy6Var.d);
        ImageView imageView = hx6Var.w;
        ix6 ix6Var = hx6Var.z;
        Uri uri = gy6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(ix6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = gy6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? gy6Var.e() ? ix6Var.n : ix6Var.e : ix6Var.h : ix6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new hx6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            okb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        fx6 fx6Var = new fx6(inflate);
        fx6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return fx6Var;
    }
}
