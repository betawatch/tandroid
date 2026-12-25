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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class sx0 implements View.OnLongClickListener {
    public final /* synthetic */ gy0 a;

    public sx0(gy0 gy0Var) {
        this.a = gy0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cn.g3(new Runnable(this) { // from class: qx0
                public final /* synthetic */ sx0 b;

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
                    final sx0 sx0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            gy0 gy0Var = sx0Var.a;
                            h01 h = hd9.h(1, null, gy0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    rk4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    rk4.g(e, true);
                                    str2 = str;
                                    h.T = true;
                                    h.R = str2;
                                    h.S = false;
                                    CharSequence[] charSequenceArr = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: rx0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            sx0 sx0Var2 = sx0Var;
                                            switch (b6) {
                                                case 0:
                                                    gy0 gy0Var2 = sx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                ly0 ly0Var = gy0Var2.U;
                                                                if (ly0Var != null) {
                                                                    new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                                request.setDescription(uo6.M0(2131742274, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) gy0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ly0 ly0Var2 = gy0Var2.U;
                                                                if (ly0Var2 != null) {
                                                                    new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                rk4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", gy0Var2.getContext().getPackageName());
                                                            gy0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            rk4.g(e4, true);
                                                            gy0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    gy0 gy0Var3 = sx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                ly0 ly0Var3 = gy0Var3.U;
                                                                if (ly0Var3 != null) {
                                                                    new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                                gy0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                rk4.g(e5, true);
                                                                gy0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        gy0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h.O = charSequenceArr;
                                    h.N = onClickListener;
                                    h.show();
                                    gy0Var.J = h;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = k31.x(parse, null, null, k31.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr2 = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: rx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        sx0 sx0Var2 = sx0Var;
                                        switch (b6) {
                                            case 0:
                                                gy0 gy0Var2 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var = gy0Var2.U;
                                                            if (ly0Var != null) {
                                                                new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                            request.setDescription(uo6.M0(2131742274, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) gy0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ly0 ly0Var2 = gy0Var2.U;
                                                            if (ly0Var2 != null) {
                                                                new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            rk4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", gy0Var2.getContext().getPackageName());
                                                        gy0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        rk4.g(e4, true);
                                                        gy0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                gy0 gy0Var3 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var3 = gy0Var3.U;
                                                            if (ly0Var3 != null) {
                                                                new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                            gy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            rk4.g(e5, true);
                                                            gy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    gy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr2;
                                h.N = onClickListener2;
                                h.show();
                                gy0Var.J = h;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr22 = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: rx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    sx0 sx0Var2 = sx0Var;
                                    switch (b6) {
                                        case 0:
                                            gy0 gy0Var2 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var = gy0Var2.U;
                                                        if (ly0Var != null) {
                                                            new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                        request.setDescription(uo6.M0(2131742274, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) gy0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ly0 ly0Var2 = gy0Var2.U;
                                                        if (ly0Var2 != null) {
                                                            new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        rk4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", gy0Var2.getContext().getPackageName());
                                                    gy0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    rk4.g(e4, true);
                                                    gy0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            gy0 gy0Var3 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var3 = gy0Var3.U;
                                                        if (ly0Var3 != null) {
                                                            new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                        gy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        rk4.g(e5, true);
                                                        gy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                gy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr22;
                            h.N = onClickListener22;
                            h.show();
                            gy0Var.J = h;
                            break;
                        default:
                            gy0 gy0Var2 = sx0Var.a;
                            h01 h2 = hd9.h(1, null, gy0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = k31.x(parse2, null, null, k31.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    rk4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    rk4.g(e, true);
                                    str4 = str3;
                                    h2.T = true;
                                    h2.R = str4;
                                    h2.S = false;
                                    CharSequence[] charSequenceArr3 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: rx0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            sx0 sx0Var2 = sx0Var;
                                            switch (b6) {
                                                case 0:
                                                    gy0 gy0Var22 = sx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                ly0 ly0Var = gy0Var22.U;
                                                                if (ly0Var != null) {
                                                                    new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                                request.setDescription(uo6.M0(2131742274, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                ly0 ly0Var2 = gy0Var22.U;
                                                                if (ly0Var2 != null) {
                                                                    new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                rk4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                            gy0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            rk4.g(e42, true);
                                                            gy0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    gy0 gy0Var3 = sx0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                cn.g(str6);
                                                                ly0 ly0Var3 = gy0Var3.U;
                                                                if (ly0Var3 != null) {
                                                                    new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                                gy0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                rk4.g(e5, true);
                                                                gy0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        gy0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h2.O = charSequenceArr3;
                                    h2.N = onClickListener3;
                                    h2.show();
                                    gy0Var2.J = h2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                rk4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr32 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: rx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        sx0 sx0Var2 = sx0Var;
                                        switch (b6) {
                                            case 0:
                                                gy0 gy0Var22 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var = gy0Var22.U;
                                                            if (ly0Var != null) {
                                                                new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                            request.setDescription(uo6.M0(2131742274, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ly0 ly0Var2 = gy0Var22.U;
                                                            if (ly0Var2 != null) {
                                                                new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            rk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                        gy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        rk4.g(e42, true);
                                                        gy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                gy0 gy0Var3 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var3 = gy0Var3.U;
                                                            if (ly0Var3 != null) {
                                                                new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                            gy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            rk4.g(e52, true);
                                                            gy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    gy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr32;
                                h2.N = onClickListener32;
                                h2.show();
                                gy0Var2.J = h2;
                            }
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr322 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: rx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    sx0 sx0Var2 = sx0Var;
                                    switch (b6) {
                                        case 0:
                                            gy0 gy0Var22 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var = gy0Var22.U;
                                                        if (ly0Var != null) {
                                                            new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                        request.setDescription(uo6.M0(2131742274, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ly0 ly0Var2 = gy0Var22.U;
                                                        if (ly0Var2 != null) {
                                                            new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        rk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                    gy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    rk4.g(e42, true);
                                                    gy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            gy0 gy0Var3 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var3 = gy0Var3.U;
                                                        if (ly0Var3 != null) {
                                                            new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                        gy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        rk4.g(e52, true);
                                                        gy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                gy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr322;
                            h2.N = onClickListener322;
                            h2.show();
                            gy0Var2.J = h2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        cn.g3(new Runnable(this) { // from class: qx0
            public final /* synthetic */ sx0 b;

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
                final sx0 sx0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        gy0 gy0Var = sx0Var.a;
                        h01 h = hd9.h(1, null, gy0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                rk4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                rk4.g(e, true);
                                str2 = str;
                                h.T = true;
                                h.R = str2;
                                h.S = false;
                                CharSequence[] charSequenceArr22 = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: rx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        sx0 sx0Var2 = sx0Var;
                                        switch (b6) {
                                            case 0:
                                                gy0 gy0Var22 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var = gy0Var22.U;
                                                            if (ly0Var != null) {
                                                                new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                            request.setDescription(uo6.M0(2131742274, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ly0 ly0Var2 = gy0Var22.U;
                                                            if (ly0Var2 != null) {
                                                                new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            rk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                        gy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        rk4.g(e42, true);
                                                        gy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                gy0 gy0Var3 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var3 = gy0Var3.U;
                                                            if (ly0Var3 != null) {
                                                                new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                            gy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            rk4.g(e52, true);
                                                            gy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    gy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.O = charSequenceArr22;
                                h.N = onClickListener22;
                                h.show();
                                gy0Var.J = h;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = k31.x(parse, null, null, k31.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.T = true;
                            h.R = str2;
                            h.S = false;
                            CharSequence[] charSequenceArr222 = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: rx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    sx0 sx0Var2 = sx0Var;
                                    switch (b6) {
                                        case 0:
                                            gy0 gy0Var22 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var = gy0Var22.U;
                                                        if (ly0Var != null) {
                                                            new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                        request.setDescription(uo6.M0(2131742274, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ly0 ly0Var2 = gy0Var22.U;
                                                        if (ly0Var2 != null) {
                                                            new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        rk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                    gy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    rk4.g(e42, true);
                                                    gy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            gy0 gy0Var3 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var3 = gy0Var3.U;
                                                        if (ly0Var3 != null) {
                                                            new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                        gy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        rk4.g(e52, true);
                                                        gy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                gy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.O = charSequenceArr222;
                            h.N = onClickListener222;
                            h.show();
                            gy0Var.J = h;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        h.T = true;
                        h.R = str2;
                        h.S = false;
                        CharSequence[] charSequenceArr2222 = {uo6.M0(2131747357, null), uo6.M0(2131747359, null), uo6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: rx0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                sx0 sx0Var2 = sx0Var;
                                switch (b6) {
                                    case 0:
                                        gy0 gy0Var22 = sx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    ly0 ly0Var = gy0Var22.U;
                                                    if (ly0Var != null) {
                                                        new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                    request.setDescription(uo6.M0(2131742274, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ly0 ly0Var2 = gy0Var22.U;
                                                    if (ly0Var2 != null) {
                                                        new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    rk4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                gy0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                rk4.g(e42, true);
                                                gy0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        gy0 gy0Var3 = sx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    ly0 ly0Var3 = gy0Var3.U;
                                                    if (ly0Var3 != null) {
                                                        new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                    gy0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    rk4.g(e52, true);
                                                    gy0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            gy0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h.O = charSequenceArr2222;
                        h.N = onClickListener2222;
                        h.show();
                        gy0Var.J = h;
                        break;
                    default:
                        gy0 gy0Var2 = sx0Var.a;
                        h01 h2 = hd9.h(1, null, gy0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = k31.x(parse2, null, null, k31.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                rk4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                rk4.g(e, true);
                                str4 = str3;
                                h2.T = true;
                                h2.R = str4;
                                h2.S = false;
                                CharSequence[] charSequenceArr322 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: rx0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        sx0 sx0Var2 = sx0Var;
                                        switch (b6) {
                                            case 0:
                                                gy0 gy0Var22 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var = gy0Var22.U;
                                                            if (ly0Var != null) {
                                                                new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                            request.setDescription(uo6.M0(2131742274, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            ly0 ly0Var2 = gy0Var22.U;
                                                            if (ly0Var2 != null) {
                                                                new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            rk4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                        gy0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        rk4.g(e42, true);
                                                        gy0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                gy0 gy0Var3 = sx0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            cn.g(str6);
                                                            ly0 ly0Var3 = gy0Var3.U;
                                                            if (ly0Var3 != null) {
                                                                new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                            gy0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            rk4.g(e52, true);
                                                            gy0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    gy0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.O = charSequenceArr322;
                                h2.N = onClickListener322;
                                h2.show();
                                gy0Var2.J = h2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            rk4.g(e, true);
                            str4 = str3;
                            h2.T = true;
                            h2.R = str4;
                            h2.S = false;
                            CharSequence[] charSequenceArr3222 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: rx0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    sx0 sx0Var2 = sx0Var;
                                    switch (b6) {
                                        case 0:
                                            gy0 gy0Var22 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var = gy0Var22.U;
                                                        if (ly0Var != null) {
                                                            new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                        request.setDescription(uo6.M0(2131742274, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        ly0 ly0Var2 = gy0Var22.U;
                                                        if (ly0Var2 != null) {
                                                            new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        rk4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                    gy0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    rk4.g(e42, true);
                                                    gy0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            gy0 gy0Var3 = sx0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        cn.g(str6);
                                                        ly0 ly0Var3 = gy0Var3.U;
                                                        if (ly0Var3 != null) {
                                                            new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                        gy0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        rk4.g(e52, true);
                                                        gy0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                gy0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.O = charSequenceArr3222;
                            h2.N = onClickListener3222;
                            h2.show();
                            gy0Var2.J = h2;
                        }
                        h2.T = true;
                        h2.R = str4;
                        h2.S = false;
                        CharSequence[] charSequenceArr32222 = {uo6.M0(2131747359, null), uo6.M0(2131754934, null), uo6.M0(2131751685, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: rx0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                sx0 sx0Var2 = sx0Var;
                                switch (b6) {
                                    case 0:
                                        gy0 gy0Var22 = sx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    ly0 ly0Var = gy0Var22.U;
                                                    if (ly0Var != null) {
                                                        new b61(ly0Var, ly0Var.e).k(false).k(true);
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
                                                    request.setDescription(uo6.M0(2131742274, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) gy0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    ly0 ly0Var2 = gy0Var22.U;
                                                    if (ly0Var2 != null) {
                                                        new b61(ly0Var2, ly0Var2.e).Q(R.raw.ic_download, 36, cn.W2(uo6.a0(null, null, 2131742273, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    rk4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", gy0Var22.getContext().getPackageName());
                                                gy0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                rk4.g(e42, true);
                                                gy0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        gy0 gy0Var3 = sx0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    cn.g(str6);
                                                    ly0 ly0Var3 = gy0Var3.U;
                                                    if (ly0Var3 != null) {
                                                        new b61(ly0Var3, ly0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", gy0Var3.getContext().getPackageName());
                                                    gy0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    rk4.g(e52, true);
                                                    gy0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            gy0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h2.O = charSequenceArr32222;
                        h2.N = onClickListener32222;
                        h2.show();
                        gy0Var2.J = h2;
                }
            }
        });
        return true;
    }
}
