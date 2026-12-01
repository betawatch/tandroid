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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class oy6 extends bc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ py6 r;

    public oy6(py6 py6Var) {
        this.r = py6Var;
        Context context = py6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = kze.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = kze.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = kze.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = kze.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        py6 py6Var = this.r;
        arrayList.add(new my6(py6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = py6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new my6((nz6) obj));
        }
        f();
    }

    @Override // bc9
    public final int b() {
        return this.c.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((my6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        my6 my6Var = (my6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((ly6) yc9Var).v.setText(my6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        ny6 ny6Var = (ny6) yc9Var;
        nz6 nz6Var = (nz6) my6Var.a;
        View view = ny6Var.v;
        view.setVisibility(0);
        ny6Var.x.setVisibility(4);
        view.setOnClickListener(new ee3(ny6Var, nz6Var, b));
        ny6Var.y.setText(nz6Var.d);
        ImageView imageView = ny6Var.w;
        oy6 oy6Var = ny6Var.z;
        Uri uri = nz6Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(oy6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = nz6Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? nz6Var.e() ? oy6Var.n : oy6Var.e : oy6Var.h : oy6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new ny6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            qmb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        ly6 ly6Var = new ly6(inflate);
        ly6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return ly6Var;
    }
}
