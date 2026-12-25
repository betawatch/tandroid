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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f87 extends zn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ g87 r;

    public f87(g87 g87Var) {
        this.r = g87Var;
        Context context = g87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = vgf.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = vgf.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = vgf.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = vgf.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        g87 g87Var = this.r;
        arrayList.add(new d87(g87Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = g87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new d87((e97) obj));
        }
        f();
    }

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((d87) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        d87 d87Var = (d87) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((c87) vo9Var).v.setText(d87Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        e87 e87Var = (e87) vo9Var;
        e97 e97Var = (e97) d87Var.a;
        View view = e87Var.v;
        view.setVisibility(0);
        e87Var.x.setVisibility(4);
        view.setOnClickListener(new ui3(e87Var, e97Var, b));
        e87Var.y.setText(e97Var.d);
        ImageView imageView = e87Var.w;
        f87 f87Var = e87Var.z;
        Uri uri = e97Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(f87Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = e97Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? e97Var.e() ? f87Var.n : f87Var.e : f87Var.h : f87Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new e87(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            qac.e();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        c87 c87Var = new c87(inflate);
        c87Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return c87Var;
    }
}
