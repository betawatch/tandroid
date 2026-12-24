// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class tx0 implements View.OnLongClickListener {
    public final /* synthetic */ hy0 a;

    public tx0(hy0 hy0Var) {
        this.a = hy0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cn.g3(new Runnable(this) { // from class: rx0
                public final /* synthetic */ tx0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final tx0 tx0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            hy0 hy0Var = tx0Var.a;
                            i01 h = dg9.h(1, null, hy0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    tk4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    tk4.g(e, true);
                                    str2 = str;
                                    h.T = true;
                                    h.R = str2;
                                    h.S = false;
                                    CharSequence[] charSequenceArr = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: sx0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            tx0 tx0Var2 = tx0Var;
                                            switch (b6) {
                                                case 0:
                                                    hy0 hy0Var2 = tx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                my0 my0Var = hy0Var2.U;
                                                                if (my0Var != null) {
                                                                    new d61(my0Var, my0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(xo6.M0(2131742271, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) hy0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                my0 my0Var2 = hy0Var2.U;
                                                                if (my0Var2 != null) {
                                                                    new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                tk4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", hy0Var2.getContext().getPackageName());
                                                            hy0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            tk4.g(e4, true);
                                                            hy0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    hy0 hy0Var3 = tx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                my0 my0Var3 = hy0Var3.U;
                                                                if (my0Var3 != null) {
                                                                    new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                                hy0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                tk4.g(e5, true);
                                                                hy0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        hy0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h.O = charSequenceArr;
                                    h.N = onClickListener;
                                    h.show();
                                    hy0Var.J = h;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = m31.x(parse, null, null, m31.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr2 = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: sx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        tx0 tx0Var2 = tx0Var;
                                        switch (b6) {
                                            case 0:
                                                hy0 hy0Var2 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var = hy0Var2.U;
                                                            if (my0Var != null) {
                                                                new d61(my0Var, my0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(xo6.M0(2131742271, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) hy0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            my0 my0Var2 = hy0Var2.U;
                                                            if (my0Var2 != null) {
                                                                new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            tk4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", hy0Var2.getContext().getPackageName());
                                                        hy0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        tk4.g(e4, true);
                                                        hy0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                hy0 hy0Var3 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var3 = hy0Var3.U;
                                                            if (my0Var3 != null) {
                                                                new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                            hy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            tk4.g(e5, true);
                                                            hy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    hy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr2;
                                h.N = onClickListener2;
                                h.show();
                                hy0Var.J = h;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr22 = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: sx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    tx0 tx0Var2 = tx0Var;
                                    switch (b6) {
                                        case 0:
                                            hy0 hy0Var2 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var = hy0Var2.U;
                                                        if (my0Var != null) {
                                                            new d61(my0Var, my0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(xo6.M0(2131742271, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) hy0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        my0 my0Var2 = hy0Var2.U;
                                                        if (my0Var2 != null) {
                                                            new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        tk4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", hy0Var2.getContext().getPackageName());
                                                    hy0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    tk4.g(e4, true);
                                                    hy0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            hy0 hy0Var3 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var3 = hy0Var3.U;
                                                        if (my0Var3 != null) {
                                                            new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                        hy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        tk4.g(e5, true);
                                                        hy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                hy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr22;
                            h.N = onClickListener22;
                            h.show();
                            hy0Var.J = h;
                            break;
                        default:
                            hy0 hy0Var2 = tx0Var.a;
                            i01 h2 = dg9.h(1, null, hy0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = m31.x(parse2, null, null, m31.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    tk4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    tk4.g(e, true);
                                    str4 = str3;
                                    h2.T = true;
                                    h2.R = str4;
                                    h2.S = false;
                                    CharSequence[] charSequenceArr3 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: sx0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            tx0 tx0Var2 = tx0Var;
                                            switch (b6) {
                                                case 0:
                                                    hy0 hy0Var22 = tx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                my0 my0Var = hy0Var22.U;
                                                                if (my0Var != null) {
                                                                    new d61(my0Var, my0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(xo6.M0(2131742271, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                my0 my0Var2 = hy0Var22.U;
                                                                if (my0Var2 != null) {
                                                                    new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                tk4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                            hy0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            tk4.g(e42, true);
                                                            hy0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    hy0 hy0Var3 = tx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                my0 my0Var3 = hy0Var3.U;
                                                                if (my0Var3 != null) {
                                                                    new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                                hy0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                tk4.g(e5, true);
                                                                hy0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        hy0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h2.O = charSequenceArr3;
                                    h2.N = onClickListener3;
                                    h2.show();
                                    hy0Var2.J = h2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                tk4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr32 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: sx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        tx0 tx0Var2 = tx0Var;
                                        switch (b6) {
                                            case 0:
                                                hy0 hy0Var22 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var = hy0Var22.U;
                                                            if (my0Var != null) {
                                                                new d61(my0Var, my0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(xo6.M0(2131742271, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            my0 my0Var2 = hy0Var22.U;
                                                            if (my0Var2 != null) {
                                                                new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            tk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                        hy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        tk4.g(e42, true);
                                                        hy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                hy0 hy0Var3 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var3 = hy0Var3.U;
                                                            if (my0Var3 != null) {
                                                                new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                            hy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            tk4.g(e52, true);
                                                            hy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    hy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr32;
                                h2.N = onClickListener32;
                                h2.show();
                                hy0Var2.J = h2;
                            }
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr322 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: sx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    tx0 tx0Var2 = tx0Var;
                                    switch (b6) {
                                        case 0:
                                            hy0 hy0Var22 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var = hy0Var22.U;
                                                        if (my0Var != null) {
                                                            new d61(my0Var, my0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(xo6.M0(2131742271, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        my0 my0Var2 = hy0Var22.U;
                                                        if (my0Var2 != null) {
                                                            new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        tk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                    hy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    tk4.g(e42, true);
                                                    hy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            hy0 hy0Var3 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var3 = hy0Var3.U;
                                                        if (my0Var3 != null) {
                                                            new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                        hy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        tk4.g(e52, true);
                                                        hy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                hy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr322;
                            h2.N = onClickListener322;
                            h2.show();
                            hy0Var2.J = h2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        cn.g3(new Runnable(this) { // from class: rx0
            public final /* synthetic */ tx0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final tx0 tx0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        hy0 hy0Var = tx0Var.a;
                        i01 h = dg9.h(1, null, hy0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                tk4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                tk4.g(e, true);
                                str2 = str;
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr22 = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: sx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        tx0 tx0Var2 = tx0Var;
                                        switch (b6) {
                                            case 0:
                                                hy0 hy0Var22 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var = hy0Var22.U;
                                                            if (my0Var != null) {
                                                                new d61(my0Var, my0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(xo6.M0(2131742271, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            my0 my0Var2 = hy0Var22.U;
                                                            if (my0Var2 != null) {
                                                                new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            tk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                        hy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        tk4.g(e42, true);
                                                        hy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                hy0 hy0Var3 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var3 = hy0Var3.U;
                                                            if (my0Var3 != null) {
                                                                new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                            hy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            tk4.g(e52, true);
                                                            hy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    hy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr22;
                                h.N = onClickListener22;
                                h.show();
                                hy0Var.J = h;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = m31.x(parse, null, null, m31.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr222 = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: sx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    tx0 tx0Var2 = tx0Var;
                                    switch (b6) {
                                        case 0:
                                            hy0 hy0Var22 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var = hy0Var22.U;
                                                        if (my0Var != null) {
                                                            new d61(my0Var, my0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(xo6.M0(2131742271, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        my0 my0Var2 = hy0Var22.U;
                                                        if (my0Var2 != null) {
                                                            new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        tk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                    hy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    tk4.g(e42, true);
                                                    hy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            hy0 hy0Var3 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var3 = hy0Var3.U;
                                                        if (my0Var3 != null) {
                                                            new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                        hy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        tk4.g(e52, true);
                                                        hy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                hy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr222;
                            h.N = onClickListener222;
                            h.show();
                            hy0Var.J = h;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        h.T = true;
                        h.R = str2;
                        h.S = false;
                        CharSequence[] charSequenceArr2222 = {xo6.M0(2131747354, null), xo6.M0(2131747356, null), xo6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: sx0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                tx0 tx0Var2 = tx0Var;
                                switch (b6) {
                                    case 0:
                                        hy0 hy0Var22 = tx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    my0 my0Var = hy0Var22.U;
                                                    if (my0Var != null) {
                                                        new d61(my0Var, my0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(xo6.M0(2131742271, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    my0 my0Var2 = hy0Var22.U;
                                                    if (my0Var2 != null) {
                                                        new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    tk4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                hy0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                tk4.g(e42, true);
                                                hy0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        hy0 hy0Var3 = tx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    my0 my0Var3 = hy0Var3.U;
                                                    if (my0Var3 != null) {
                                                        new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                    hy0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    tk4.g(e52, true);
                                                    hy0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            hy0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h.O = charSequenceArr2222;
                        h.N = onClickListener2222;
                        h.show();
                        hy0Var.J = h;
                        break;
                    default:
                        hy0 hy0Var2 = tx0Var.a;
                        i01 h2 = dg9.h(1, null, hy0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = m31.x(parse2, null, null, m31.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                tk4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                tk4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr322 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: sx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        tx0 tx0Var2 = tx0Var;
                                        switch (b6) {
                                            case 0:
                                                hy0 hy0Var22 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var = hy0Var22.U;
                                                            if (my0Var != null) {
                                                                new d61(my0Var, my0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(xo6.M0(2131742271, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            my0 my0Var2 = hy0Var22.U;
                                                            if (my0Var2 != null) {
                                                                new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            tk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                        hy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        tk4.g(e42, true);
                                                        hy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                hy0 hy0Var3 = tx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            my0 my0Var3 = hy0Var3.U;
                                                            if (my0Var3 != null) {
                                                                new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                            hy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            tk4.g(e52, true);
                                                            hy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    hy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr322;
                                h2.N = onClickListener322;
                                h2.show();
                                hy0Var2.J = h2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            tk4.g(e, true);
                            str4 = str3;
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr3222 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: sx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    tx0 tx0Var2 = tx0Var;
                                    switch (b6) {
                                        case 0:
                                            hy0 hy0Var22 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var = hy0Var22.U;
                                                        if (my0Var != null) {
                                                            new d61(my0Var, my0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(xo6.M0(2131742271, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        my0 my0Var2 = hy0Var22.U;
                                                        if (my0Var2 != null) {
                                                            new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        tk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                    hy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    tk4.g(e42, true);
                                                    hy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            hy0 hy0Var3 = tx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        my0 my0Var3 = hy0Var3.U;
                                                        if (my0Var3 != null) {
                                                            new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                        hy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        tk4.g(e52, true);
                                                        hy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                hy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr3222;
                            h2.N = onClickListener3222;
                            h2.show();
                            hy0Var2.J = h2;
                        }
                        h2.T = true;
                        h2.R = str4;
                        h2.S = false;
                        CharSequence[] charSequenceArr32222 = {xo6.M0(2131747356, null), xo6.M0(2131754934, null), xo6.M0(2131751685, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: sx0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                tx0 tx0Var2 = tx0Var;
                                switch (b6) {
                                    case 0:
                                        hy0 hy0Var22 = tx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    my0 my0Var = hy0Var22.U;
                                                    if (my0Var != null) {
                                                        new d61(my0Var, my0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(xo6.M0(2131742271, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) hy0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    my0 my0Var2 = hy0Var22.U;
                                                    if (my0Var2 != null) {
                                                        new d61(my0Var2, my0Var2.e).Q(R.raw.ic_download, 36, cn.W2(xo6.a0(null, null, 2131742270, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    tk4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", hy0Var22.getContext().getPackageName());
                                                hy0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                tk4.g(e42, true);
                                                hy0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        hy0 hy0Var3 = tx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    my0 my0Var3 = hy0Var3.U;
                                                    if (my0Var3 != null) {
                                                        new d61(my0Var3, my0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", hy0Var3.getContext().getPackageName());
                                                    hy0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    tk4.g(e52, true);
                                                    hy0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            hy0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h2.O = charSequenceArr32222;
                        h2.N = onClickListener32222;
                        h2.show();
                        hy0Var2.J = h2;
                }
            }
        });
        return true;
    }
}
