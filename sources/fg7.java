// default package

import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fg7 {
    public static void a(TLRPC.Message message, TLRPC.TL_message tL_message) {
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
        tL_message.voiceTranscriptionWords = message.voiceTranscriptionWords;
        tL_message.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.videoSpeechLanguage = message.videoSpeechLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedPoll = message.translatedPoll;
        tL_message.translatedText = message.translatedText;
        tL_message.translatedRichMessage = message.translatedRichMessage;
        tL_message.errorAllowedPriceStars = message.errorAllowedPriceStars;
        tL_message.errorNewPriceStars = message.errorNewPriceStars;
        tL_message.translatedVoiceTranscription = message.translatedVoiceTranscription;
        tL_message.summarizedOpen = message.summarizedOpen;
        tL_message.summaryText = message.summaryText;
        tL_message.translatedSummaryText = message.translatedSummaryText;
        tL_message.translatedSummaryLanguage = message.translatedSummaryLanguage;
    }

    public static void b(TLRPC.Message message, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new eg7(message).readParams(nativeByteBuffer, true);
        } else {
            zq4.h(uwb.i(readInt32, "can't read params version = "));
        }
    }

    public static NativeByteBuffer c(TLRPC.Message message) {
        TLRPC.MessageAction messageAction = message.action;
        if (!((messageAction instanceof TLRPC.TL_messageActionGramTransfer) && ((TLRPC.TL_messageActionGramTransfer) messageAction).comment_encrypted_preparing) && message.voiceTranscription == null && message.translatedVoiceTranscription == null && !message.voiceTranscriptionOpen && !message.summarizedOpen && message.summaryText == null && message.translatedSummaryLanguage == null && message.translatedSummaryText == null && !message.voiceTranscriptionFinal && !message.voiceTranscriptionRated && !message.voiceTranscriptionForce && message.voiceTranscriptionId == 0 && !message.voiceTranscriptionLocal && message.voiceTranscriptionWords == null && !message.voiceTranscriptionExpanded && !message.premiumEffectWasPlayed && message.originalLanguage == null && message.videoSpeechLanguage == null && message.translatedToLanguage == null && message.translatedPoll == null && message.translatedText == null && message.translatedRichMessage == null && message.errorAllowedPriceStars == 0 && message.errorNewPriceStars == 0) {
            return null;
        }
        eg7 eg7Var = new eg7(message);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(eg7Var.getObjectSize());
            eg7Var.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
